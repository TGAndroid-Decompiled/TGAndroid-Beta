package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class l32 extends p22 implements ov7, qb4 {
    public final on0 J;
    public final FrameLayout K;
    public final t22 L;
    public final za M;
    public final z22 N;
    public final rm3 O;
    public String P;
    public int Q;
    public boolean R;
    public boolean S;
    public ArrayList T;
    public final HashSet U;
    public final hj7 V;
    public final ArrayList W;
    public final ArrayList a0;
    public final ArrayList b0;
    public i32 c0;
    public bb7 d0;
    public final boolean e0;
    public final byte f0;
    public final byte g0;
    public final c32 h0;
    public int i0;
    public int j0;
    public String k0;
    public boolean l0;
    public final c32 m0;
    public int n0;
    public boolean o0;
    public int p0;
    public String q0;
    public final c32 r0;
    public boolean s0;
    public TLRPC.User t0;
    public boolean u0;
    public boolean v0;
    public String w0;
    public int x0;
    public boolean y0;

    public l32(b32 b32Var, ayb aybVar, Context context) {
        super(b32Var, aybVar, context);
        FrameLayout frameLayout;
        this.J = new on0(0, this, f73.h, 380L, false);
        this.Q = -1;
        this.T = new ArrayList();
        this.U = new HashSet();
        this.W = new ArrayList();
        this.a0 = new ArrayList();
        this.b0 = new ArrayList();
        this.e0 = true;
        this.f0 = (byte) 2;
        this.g0 = (byte) 3;
        this.h0 = new Runnable(this) {
            public final l32 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                switch (r2) {
                    case 0:
                        za zaVar = this.b.M;
                        int i = -1;
                        boolean canScrollVertically = zaVar.canScrollVertically(-1);
                        int i2 = -1;
                        int i3 = 0;
                        while (true) {
                            if (i3 < zaVar.getChildCount()) {
                                View childAt = zaVar.getChildAt(i3);
                                int T = RecyclerView.T(childAt);
                                int top = childAt.getTop();
                                if (T >= 0) {
                                    i2 = top;
                                    i = T;
                                } else {
                                    i3++;
                                    i2 = top;
                                    i = T;
                                }
                            }
                        }
                        zaVar.h3.O(true);
                        if (!canScrollVertically) {
                            zaVar.g3.g1(0, 0);
                            return;
                        } else if (i >= 0) {
                            zaVar.g3.g1(i, i2 - zaVar.getPaddingTop());
                            return;
                        } else {
                            return;
                        }
                    case 1:
                        l32 l32Var = this.b;
                        String[] strArr = {"_id", "artist", "title", "_data", "duration", "album"};
                        ArrayList arrayList = new ArrayList();
                        try {
                            Cursor query = a.b.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, strArr, "is_music != 0", null, "title");
                            int i4 = -2000000000;
                            while (query.moveToNext()) {
                                ?? obj = new Object();
                                query.getInt(0);
                                obj.a = query.getString(1);
                                obj.b = query.getString(2);
                                obj.d = query.getString(3);
                                obj.c = (int) (query.getLong(4) / 1000);
                                query.getString(5);
                                File file = new File(obj.d);
                                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                tL_message.out = true;
                                tL_message.id = i4;
                                tL_message.peer_id = new TLRPC.TL_peerUser();
                                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                tL_message.from_id = tL_peerUser;
                                TLRPC.Peer peer = tL_message.peer_id;
                                long e = glc.h(l32Var.d.N2).e();
                                tL_peerUser.user_id = e;
                                peer.user_id = e;
                                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                tL_message.message = "";
                                tL_message.attachPath = obj.d;
                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                tL_message.media = tL_messageMediaDocument;
                                tL_messageMediaDocument.flags |= 3;
                                tL_messageMediaDocument.document = new TLRPC.TL_document();
                                tL_message.flags |= 768;
                                String E = xf4.E(file);
                                TLRPC.Document document = tL_message.media.document;
                                document.id = 0L;
                                document.access_hash = 0L;
                                document.file_reference = new byte[0];
                                document.date = tL_message.date;
                                StringBuilder sb = new StringBuilder();
                                sb.append("audio/");
                                if (E.length() <= 0) {
                                    E = "mp3";
                                }
                                sb.append(E);
                                document.mime_type = sb.toString();
                                tL_message.media.document.size = (int) file.length();
                                tL_message.media.document.dc_id = 0;
                                TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
                                tL_documentAttributeAudio.duration = obj.c;
                                tL_documentAttributeAudio.title = obj.b;
                                tL_documentAttributeAudio.performer = obj.a;
                                tL_documentAttributeAudio.flags |= 3;
                                tL_message.media.document.attributes.add(tL_documentAttributeAudio);
                                TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
                                tL_documentAttributeFilename.file_name = file.getName();
                                tL_message.media.document.attributes.add(tL_documentAttributeFilename);
                                obj.e = new bb7(l32Var.d.N2, tL_message, false, true);
                                o10 a = o10.a(file);
                                if (a != null && a.o != null) {
                                    int M = bm.M(44.0f);
                                    Bitmap bitmap = a.o;
                                    if (bitmap.getWidth() <= M && bitmap.getHeight() <= M) {
                                        obj.e.J1 = bitmap;
                                    } else {
                                        float f = M;
                                        float min = Math.min(f / bitmap.getWidth(), f / bitmap.getHeight());
                                        obj.e.J1 = Bitmap.createScaledBitmap(bitmap, (int) (bitmap.getWidth() * min), (int) (bitmap.getHeight() * min), true);
                                    }
                                }
                                arrayList.add(obj);
                                i4--;
                            }
                            query.close();
                        } catch (Exception e2) {
                            cg4.g(e2, true);
                        }
                        bm.f3(new kz1(l32Var, arrayList, (byte) 8));
                        return;
                    case 2:
                        this.b.f0();
                        return;
                    case 3:
                        this.b.g0();
                        return;
                    default:
                        l32 l32Var2 = this.b;
                        l32Var2.d0();
                        l32Var2.N.invalidate();
                        l32Var2.d.q1(l32Var2, 0);
                        return;
                }
            }
        };
        this.j0 = -1;
        this.m0 = new Runnable(this) {
            public final l32 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                switch (r2) {
                    case 0:
                        za zaVar = this.b.M;
                        int i = -1;
                        boolean canScrollVertically = zaVar.canScrollVertically(-1);
                        int i2 = -1;
                        int i3 = 0;
                        while (true) {
                            if (i3 < zaVar.getChildCount()) {
                                View childAt = zaVar.getChildAt(i3);
                                int T = RecyclerView.T(childAt);
                                int top = childAt.getTop();
                                if (T >= 0) {
                                    i2 = top;
                                    i = T;
                                } else {
                                    i3++;
                                    i2 = top;
                                    i = T;
                                }
                            }
                        }
                        zaVar.h3.O(true);
                        if (!canScrollVertically) {
                            zaVar.g3.g1(0, 0);
                            return;
                        } else if (i >= 0) {
                            zaVar.g3.g1(i, i2 - zaVar.getPaddingTop());
                            return;
                        } else {
                            return;
                        }
                    case 1:
                        l32 l32Var = this.b;
                        String[] strArr = {"_id", "artist", "title", "_data", "duration", "album"};
                        ArrayList arrayList = new ArrayList();
                        try {
                            Cursor query = a.b.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, strArr, "is_music != 0", null, "title");
                            int i4 = -2000000000;
                            while (query.moveToNext()) {
                                ?? obj = new Object();
                                query.getInt(0);
                                obj.a = query.getString(1);
                                obj.b = query.getString(2);
                                obj.d = query.getString(3);
                                obj.c = (int) (query.getLong(4) / 1000);
                                query.getString(5);
                                File file = new File(obj.d);
                                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                tL_message.out = true;
                                tL_message.id = i4;
                                tL_message.peer_id = new TLRPC.TL_peerUser();
                                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                tL_message.from_id = tL_peerUser;
                                TLRPC.Peer peer = tL_message.peer_id;
                                long e = glc.h(l32Var.d.N2).e();
                                tL_peerUser.user_id = e;
                                peer.user_id = e;
                                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                tL_message.message = "";
                                tL_message.attachPath = obj.d;
                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                tL_message.media = tL_messageMediaDocument;
                                tL_messageMediaDocument.flags |= 3;
                                tL_messageMediaDocument.document = new TLRPC.TL_document();
                                tL_message.flags |= 768;
                                String E = xf4.E(file);
                                TLRPC.Document document = tL_message.media.document;
                                document.id = 0L;
                                document.access_hash = 0L;
                                document.file_reference = new byte[0];
                                document.date = tL_message.date;
                                StringBuilder sb = new StringBuilder();
                                sb.append("audio/");
                                if (E.length() <= 0) {
                                    E = "mp3";
                                }
                                sb.append(E);
                                document.mime_type = sb.toString();
                                tL_message.media.document.size = (int) file.length();
                                tL_message.media.document.dc_id = 0;
                                TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
                                tL_documentAttributeAudio.duration = obj.c;
                                tL_documentAttributeAudio.title = obj.b;
                                tL_documentAttributeAudio.performer = obj.a;
                                tL_documentAttributeAudio.flags |= 3;
                                tL_message.media.document.attributes.add(tL_documentAttributeAudio);
                                TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
                                tL_documentAttributeFilename.file_name = file.getName();
                                tL_message.media.document.attributes.add(tL_documentAttributeFilename);
                                obj.e = new bb7(l32Var.d.N2, tL_message, false, true);
                                o10 a = o10.a(file);
                                if (a != null && a.o != null) {
                                    int M = bm.M(44.0f);
                                    Bitmap bitmap = a.o;
                                    if (bitmap.getWidth() <= M && bitmap.getHeight() <= M) {
                                        obj.e.J1 = bitmap;
                                    } else {
                                        float f = M;
                                        float min = Math.min(f / bitmap.getWidth(), f / bitmap.getHeight());
                                        obj.e.J1 = Bitmap.createScaledBitmap(bitmap, (int) (bitmap.getWidth() * min), (int) (bitmap.getHeight() * min), true);
                                    }
                                }
                                arrayList.add(obj);
                                i4--;
                            }
                            query.close();
                        } catch (Exception e2) {
                            cg4.g(e2, true);
                        }
                        bm.f3(new kz1(l32Var, arrayList, (byte) 8));
                        return;
                    case 2:
                        this.b.f0();
                        return;
                    case 3:
                        this.b.g0();
                        return;
                    default:
                        l32 l32Var2 = this.b;
                        l32Var2.d0();
                        l32Var2.N.invalidate();
                        l32Var2.d.q1(l32Var2, 0);
                        return;
                }
            }
        };
        this.p0 = -1;
        this.r0 = new Runnable(this) {
            public final l32 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                switch (r2) {
                    case 0:
                        za zaVar = this.b.M;
                        int i = -1;
                        boolean canScrollVertically = zaVar.canScrollVertically(-1);
                        int i2 = -1;
                        int i3 = 0;
                        while (true) {
                            if (i3 < zaVar.getChildCount()) {
                                View childAt = zaVar.getChildAt(i3);
                                int T = RecyclerView.T(childAt);
                                int top = childAt.getTop();
                                if (T >= 0) {
                                    i2 = top;
                                    i = T;
                                } else {
                                    i3++;
                                    i2 = top;
                                    i = T;
                                }
                            }
                        }
                        zaVar.h3.O(true);
                        if (!canScrollVertically) {
                            zaVar.g3.g1(0, 0);
                            return;
                        } else if (i >= 0) {
                            zaVar.g3.g1(i, i2 - zaVar.getPaddingTop());
                            return;
                        } else {
                            return;
                        }
                    case 1:
                        l32 l32Var = this.b;
                        String[] strArr = {"_id", "artist", "title", "_data", "duration", "album"};
                        ArrayList arrayList = new ArrayList();
                        try {
                            Cursor query = a.b.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, strArr, "is_music != 0", null, "title");
                            int i4 = -2000000000;
                            while (query.moveToNext()) {
                                ?? obj = new Object();
                                query.getInt(0);
                                obj.a = query.getString(1);
                                obj.b = query.getString(2);
                                obj.d = query.getString(3);
                                obj.c = (int) (query.getLong(4) / 1000);
                                query.getString(5);
                                File file = new File(obj.d);
                                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                tL_message.out = true;
                                tL_message.id = i4;
                                tL_message.peer_id = new TLRPC.TL_peerUser();
                                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                tL_message.from_id = tL_peerUser;
                                TLRPC.Peer peer = tL_message.peer_id;
                                long e = glc.h(l32Var.d.N2).e();
                                tL_peerUser.user_id = e;
                                peer.user_id = e;
                                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                tL_message.message = "";
                                tL_message.attachPath = obj.d;
                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                tL_message.media = tL_messageMediaDocument;
                                tL_messageMediaDocument.flags |= 3;
                                tL_messageMediaDocument.document = new TLRPC.TL_document();
                                tL_message.flags |= 768;
                                String E = xf4.E(file);
                                TLRPC.Document document = tL_message.media.document;
                                document.id = 0L;
                                document.access_hash = 0L;
                                document.file_reference = new byte[0];
                                document.date = tL_message.date;
                                StringBuilder sb = new StringBuilder();
                                sb.append("audio/");
                                if (E.length() <= 0) {
                                    E = "mp3";
                                }
                                sb.append(E);
                                document.mime_type = sb.toString();
                                tL_message.media.document.size = (int) file.length();
                                tL_message.media.document.dc_id = 0;
                                TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
                                tL_documentAttributeAudio.duration = obj.c;
                                tL_documentAttributeAudio.title = obj.b;
                                tL_documentAttributeAudio.performer = obj.a;
                                tL_documentAttributeAudio.flags |= 3;
                                tL_message.media.document.attributes.add(tL_documentAttributeAudio);
                                TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
                                tL_documentAttributeFilename.file_name = file.getName();
                                tL_message.media.document.attributes.add(tL_documentAttributeFilename);
                                obj.e = new bb7(l32Var.d.N2, tL_message, false, true);
                                o10 a = o10.a(file);
                                if (a != null && a.o != null) {
                                    int M = bm.M(44.0f);
                                    Bitmap bitmap = a.o;
                                    if (bitmap.getWidth() <= M && bitmap.getHeight() <= M) {
                                        obj.e.J1 = bitmap;
                                    } else {
                                        float f = M;
                                        float min = Math.min(f / bitmap.getWidth(), f / bitmap.getHeight());
                                        obj.e.J1 = Bitmap.createScaledBitmap(bitmap, (int) (bitmap.getWidth() * min), (int) (bitmap.getHeight() * min), true);
                                    }
                                }
                                arrayList.add(obj);
                                i4--;
                            }
                            query.close();
                        } catch (Exception e2) {
                            cg4.g(e2, true);
                        }
                        bm.f3(new kz1(l32Var, arrayList, (byte) 8));
                        return;
                    case 2:
                        this.b.f0();
                        return;
                    case 3:
                        this.b.g0();
                        return;
                    default:
                        l32 l32Var2 = this.b;
                        l32Var2.d0();
                        l32Var2.N.invalidate();
                        l32Var2.d.q1(l32Var2, 0);
                        return;
                }
            }
        };
        this.x0 = -1000000000;
        sv7.f(this.d.N2).b(this, sv7.h2);
        sv7.f(this.d.N2).b(this, sv7.j2);
        sv7.f(this.d.N2).b(this, sv7.i2);
        sv7.f(this.d.N2).b(this, sv7.X3);
        this.S = true;
        Utilities.e.b(new Runnable(this) {
            public final l32 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                switch (r2) {
                    case 0:
                        za zaVar = this.b.M;
                        int i = -1;
                        boolean canScrollVertically = zaVar.canScrollVertically(-1);
                        int i2 = -1;
                        int i3 = 0;
                        while (true) {
                            if (i3 < zaVar.getChildCount()) {
                                View childAt = zaVar.getChildAt(i3);
                                int T = RecyclerView.T(childAt);
                                int top = childAt.getTop();
                                if (T >= 0) {
                                    i2 = top;
                                    i = T;
                                } else {
                                    i3++;
                                    i2 = top;
                                    i = T;
                                }
                            }
                        }
                        zaVar.h3.O(true);
                        if (!canScrollVertically) {
                            zaVar.g3.g1(0, 0);
                            return;
                        } else if (i >= 0) {
                            zaVar.g3.g1(i, i2 - zaVar.getPaddingTop());
                            return;
                        } else {
                            return;
                        }
                    case 1:
                        l32 l32Var = this.b;
                        String[] strArr = {"_id", "artist", "title", "_data", "duration", "album"};
                        ArrayList arrayList = new ArrayList();
                        try {
                            Cursor query = a.b.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, strArr, "is_music != 0", null, "title");
                            int i4 = -2000000000;
                            while (query.moveToNext()) {
                                ?? obj = new Object();
                                query.getInt(0);
                                obj.a = query.getString(1);
                                obj.b = query.getString(2);
                                obj.d = query.getString(3);
                                obj.c = (int) (query.getLong(4) / 1000);
                                query.getString(5);
                                File file = new File(obj.d);
                                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                tL_message.out = true;
                                tL_message.id = i4;
                                tL_message.peer_id = new TLRPC.TL_peerUser();
                                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                tL_message.from_id = tL_peerUser;
                                TLRPC.Peer peer = tL_message.peer_id;
                                long e = glc.h(l32Var.d.N2).e();
                                tL_peerUser.user_id = e;
                                peer.user_id = e;
                                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                tL_message.message = "";
                                tL_message.attachPath = obj.d;
                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                tL_message.media = tL_messageMediaDocument;
                                tL_messageMediaDocument.flags |= 3;
                                tL_messageMediaDocument.document = new TLRPC.TL_document();
                                tL_message.flags |= 768;
                                String E = xf4.E(file);
                                TLRPC.Document document = tL_message.media.document;
                                document.id = 0L;
                                document.access_hash = 0L;
                                document.file_reference = new byte[0];
                                document.date = tL_message.date;
                                StringBuilder sb = new StringBuilder();
                                sb.append("audio/");
                                if (E.length() <= 0) {
                                    E = "mp3";
                                }
                                sb.append(E);
                                document.mime_type = sb.toString();
                                tL_message.media.document.size = (int) file.length();
                                tL_message.media.document.dc_id = 0;
                                TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
                                tL_documentAttributeAudio.duration = obj.c;
                                tL_documentAttributeAudio.title = obj.b;
                                tL_documentAttributeAudio.performer = obj.a;
                                tL_documentAttributeAudio.flags |= 3;
                                tL_message.media.document.attributes.add(tL_documentAttributeAudio);
                                TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
                                tL_documentAttributeFilename.file_name = file.getName();
                                tL_message.media.document.attributes.add(tL_documentAttributeFilename);
                                obj.e = new bb7(l32Var.d.N2, tL_message, false, true);
                                o10 a = o10.a(file);
                                if (a != null && a.o != null) {
                                    int M = bm.M(44.0f);
                                    Bitmap bitmap = a.o;
                                    if (bitmap.getWidth() <= M && bitmap.getHeight() <= M) {
                                        obj.e.J1 = bitmap;
                                    } else {
                                        float f = M;
                                        float min = Math.min(f / bitmap.getWidth(), f / bitmap.getHeight());
                                        obj.e.J1 = Bitmap.createScaledBitmap(bitmap, (int) (bitmap.getWidth() * min), (int) (bitmap.getHeight() * min), true);
                                    }
                                }
                                arrayList.add(obj);
                                i4--;
                            }
                            query.close();
                        } catch (Exception e2) {
                            cg4.g(e2, true);
                        }
                        bm.f3(new kz1(l32Var, arrayList, (byte) 8));
                        return;
                    case 2:
                        this.b.f0();
                        return;
                    case 3:
                        this.b.g0();
                        return;
                    default:
                        l32 l32Var2 = this.b;
                        l32Var2.d0();
                        l32Var2.N.invalidate();
                        l32Var2.d.q1(l32Var2, 0);
                        return;
                }
            }
        });
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.K = frameLayout2;
        t22 t22Var = new t22(this.d, aybVar, context);
        this.L = t22Var;
        z22 z22Var = new z22(context, this.d, new f32(this));
        this.N = z22Var;
        t22Var.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
        t22Var.r.addTextChangedListener(new d7(this, (byte) 6));
        t22Var.r.setHint(ii6.M0(2131745380, null));
        frameLayout2.addView(z22Var, j3f.g());
        FrameLayout.LayoutParams d = j3f.d(-1, 48.0f, 51, 7.0f, 8.0f, 7.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d).topMargin += this.d.T.c;
        frameLayout2.addView(t22Var, d);
        ?? rm3Var = new rm3(context);
        this.O = rm3Var;
        rm3Var.setPadding(bm.M(11.0f), bm.M(21.0f), bm.M(11.0f), bm.M(21.0f));
        rm3Var.setOnAnimatedHeightChangedListener(new Runnable(this) {
            public final l32 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                switch (r2) {
                    case 0:
                        za zaVar = this.b.M;
                        int i = -1;
                        boolean canScrollVertically = zaVar.canScrollVertically(-1);
                        int i2 = -1;
                        int i3 = 0;
                        while (true) {
                            if (i3 < zaVar.getChildCount()) {
                                View childAt = zaVar.getChildAt(i3);
                                int T = RecyclerView.T(childAt);
                                int top = childAt.getTop();
                                if (T >= 0) {
                                    i2 = top;
                                    i = T;
                                } else {
                                    i3++;
                                    i2 = top;
                                    i = T;
                                }
                            }
                        }
                        zaVar.h3.O(true);
                        if (!canScrollVertically) {
                            zaVar.g3.g1(0, 0);
                            return;
                        } else if (i >= 0) {
                            zaVar.g3.g1(i, i2 - zaVar.getPaddingTop());
                            return;
                        } else {
                            return;
                        }
                    case 1:
                        l32 l32Var = this.b;
                        String[] strArr = {"_id", "artist", "title", "_data", "duration", "album"};
                        ArrayList arrayList = new ArrayList();
                        try {
                            Cursor query = a.b.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, strArr, "is_music != 0", null, "title");
                            int i4 = -2000000000;
                            while (query.moveToNext()) {
                                ?? obj = new Object();
                                query.getInt(0);
                                obj.a = query.getString(1);
                                obj.b = query.getString(2);
                                obj.d = query.getString(3);
                                obj.c = (int) (query.getLong(4) / 1000);
                                query.getString(5);
                                File file = new File(obj.d);
                                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                tL_message.out = true;
                                tL_message.id = i4;
                                tL_message.peer_id = new TLRPC.TL_peerUser();
                                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                tL_message.from_id = tL_peerUser;
                                TLRPC.Peer peer = tL_message.peer_id;
                                long e = glc.h(l32Var.d.N2).e();
                                tL_peerUser.user_id = e;
                                peer.user_id = e;
                                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                tL_message.message = "";
                                tL_message.attachPath = obj.d;
                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                tL_message.media = tL_messageMediaDocument;
                                tL_messageMediaDocument.flags |= 3;
                                tL_messageMediaDocument.document = new TLRPC.TL_document();
                                tL_message.flags |= 768;
                                String E = xf4.E(file);
                                TLRPC.Document document = tL_message.media.document;
                                document.id = 0L;
                                document.access_hash = 0L;
                                document.file_reference = new byte[0];
                                document.date = tL_message.date;
                                StringBuilder sb = new StringBuilder();
                                sb.append("audio/");
                                if (E.length() <= 0) {
                                    E = "mp3";
                                }
                                sb.append(E);
                                document.mime_type = sb.toString();
                                tL_message.media.document.size = (int) file.length();
                                tL_message.media.document.dc_id = 0;
                                TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
                                tL_documentAttributeAudio.duration = obj.c;
                                tL_documentAttributeAudio.title = obj.b;
                                tL_documentAttributeAudio.performer = obj.a;
                                tL_documentAttributeAudio.flags |= 3;
                                tL_message.media.document.attributes.add(tL_documentAttributeAudio);
                                TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
                                tL_documentAttributeFilename.file_name = file.getName();
                                tL_message.media.document.attributes.add(tL_documentAttributeFilename);
                                obj.e = new bb7(l32Var.d.N2, tL_message, false, true);
                                o10 a = o10.a(file);
                                if (a != null && a.o != null) {
                                    int M = bm.M(44.0f);
                                    Bitmap bitmap = a.o;
                                    if (bitmap.getWidth() <= M && bitmap.getHeight() <= M) {
                                        obj.e.J1 = bitmap;
                                    } else {
                                        float f = M;
                                        float min = Math.min(f / bitmap.getWidth(), f / bitmap.getHeight());
                                        obj.e.J1 = Bitmap.createScaledBitmap(bitmap, (int) (bitmap.getWidth() * min), (int) (bitmap.getHeight() * min), true);
                                    }
                                }
                                arrayList.add(obj);
                                i4--;
                            }
                            query.close();
                        } catch (Exception e2) {
                            cg4.g(e2, true);
                        }
                        bm.f3(new kz1(l32Var, arrayList, (byte) 8));
                        return;
                    case 2:
                        this.b.f0();
                        return;
                    case 3:
                        this.b.g0();
                        return;
                    default:
                        l32 l32Var2 = this.b;
                        l32Var2.d0();
                        l32Var2.N.invalidate();
                        l32Var2.d.q1(l32Var2, 0);
                        return;
                }
            }
        });
        if (b32Var.k1 != null) {
            FrameLayout frameLayout3 = new FrameLayout(context);
            rm3Var.addView(frameLayout3);
            rm3Var.j(frameLayout3, true, false);
            h32 h32Var = new h32(this, context, b32Var.k1, frameLayout2, aybVar, frameLayout3);
            frameLayout = frameLayout2;
            frameLayout3.addView(h32Var);
            rm3Var.setCallFragmentContextView(h32Var);
        } else {
            frameLayout = frameLayout2;
        }
        FrameLayout.LayoutParams d2 = j3f.d(-1, -2.0f, 51, 0.0f, 8.0f, 0.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d2).topMargin = qs9.v(27.0f, this.d.T.c, ((ViewGroup.MarginLayoutParams) d2).topMargin);
        frameLayout.addView(rm3Var, d2);
        za zaVar = new za((l32) this, context, b32Var.N2, new c(this, (byte) 27), new f32(this), new f32(this), aybVar);
        this.M = zaVar;
        zaVar.h3.r = false;
        zaVar.y1();
        setBlur3Capture(zaVar);
        this.r = true;
        this.n = true;
        zaVar.setClipToPadding(false);
        zaVar.setHorizontalScrollBarEnabled(false);
        zaVar.setVerticalScrollBarEnabled(false);
        addView(zaVar, j3f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        gzb.l(zaVar, 21, eyb.u5, aybVar);
        zaVar.setOnScrollListener(new y(this, (byte) 17));
        addView(frameLayout, j3f.e(-1, 200, 51));
        zaVar.h3.O(false);
        d0();
        int i = this.d.N2;
        this.V = new hj7(i, glc.h(i).e());
    }

    private void setAllowNestedScrollIfShown(boolean z) {
        b32 b32Var = this.d;
        if (b32Var.H1 != this && b32Var.I1 != this) {
            return;
        }
        b32Var.J = z;
    }

    @Override
    public final void C() {
        this.U.clear();
    }

    @Override
    public final void D() {
        if (this.d0 != null && MediaController.y().H(this.d0)) {
            MediaController.y().l(true, true, false, false);
        }
        this.d0 = null;
    }

    @Override
    public final void O(int i, int i2) {
        this.i0 = i2;
        d0();
    }

    @Override
    public final void U(p22 p22Var) {
        f0();
        this.V.b();
        za zaVar = this.M;
        zaVar.g3.g1(0, 0);
        zaVar.h3.O(false);
    }

    @Override
    public final void W() {
        this.M.D0(0);
    }

    @Override
    public final boolean X(final boolean z, final int i, final int i2, final long j, final boolean z2) {
        HashSet hashSet = this.U;
        if (hashSet.size() != 0 && this.c0 != null && !this.R) {
            this.R = true;
            final ArrayList arrayList = new ArrayList();
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                arrayList.add(((ku6) it.next()).e);
            }
            b32 b32Var = this.d;
            return dk.Y(b32Var.N2, b32Var.k0(), b32Var.f0() + arrayList.size(), new zmc() {
                @Override
                public final void a(Object obj) {
                    l32 l32Var = l32.this;
                    i32 i32Var = l32Var.c0;
                    b32 b32Var2 = l32Var.d;
                    i32Var.f(arrayList, b32Var2.j0().getText(), z, i, i2, j, z2, ((Long) obj).longValue());
                    b32Var2.W(true);
                }
            }, 0L);
        }
        return false;
    }

    @Override
    public final boolean a0() {
        return false;
    }

    public final void d0() {
        int i;
        b32 b32Var = this.d;
        if (b32Var.y2.J() > bm.M(20.0f)) {
            i = bm.M(8.0f);
            setAllowNestedScrollIfShown(false);
        } else {
            boolean l = b32Var.l();
            int i2 = this.i0;
            if (l) {
                i = (int) (i2 / 3.5f);
            } else {
                i = (i2 / 5) << 1;
            }
            setAllowNestedScrollIfShown(true);
        }
        int i3 = i + b32Var.T.c;
        this.M.setPadding(0, (int) (this.O.c(0.0f) + bm.M(56.0f) + i3), 0, this.f);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = sv7.i2;
        int i4 = sv7.j2;
        za zaVar = this.M;
        int i5 = sv7.h2;
        if (i != i5 && i != i4 && i != i3) {
            if (i == sv7.X3 && objArr[0] == this.V && zaVar != null) {
                zaVar.h3.O(true);
            }
        } else if (i != i5 && i != i3) {
            if (i == i4 && ((bb7) objArr[0]).T == 0) {
                int childCount = zaVar.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    View childAt = zaVar.getChildAt(i6);
                    if (childAt instanceof foa) {
                        foa foaVar = (foa) childAt;
                        if (foaVar.getMessage() != null) {
                            foaVar.g(false, true);
                        }
                    }
                }
            }
        } else {
            int childCount2 = zaVar.getChildCount();
            for (int i7 = 0; i7 < childCount2; i7++) {
                View childAt2 = zaVar.getChildAt(i7);
                if (childAt2 instanceof foa) {
                    foa foaVar2 = (foa) childAt2;
                    if (foaVar2.getMessage() != null) {
                        foaVar2.g(false, true);
                    }
                }
            }
        }
    }

    public final void e0(iic iicVar, View view) {
        if (iicVar != null) {
            int i = iicVar.d;
            if (i == this.g0) {
                this.V.b();
                return;
            } else if (i == this.e0) {
                f0();
                return;
            } else if (i == this.f0) {
                g0();
                return;
            }
        }
        if (!(view instanceof foa)) {
            return;
        }
        foa foaVar = (foa) view;
        ku6 ku6Var = (ku6) foaVar.getTag();
        b32 b32Var = this.d;
        b32Var.getClass();
        int i2 = 1;
        if (b32Var.I0) {
            this.R = true;
            ArrayList arrayList = new ArrayList();
            arrayList.add(ku6Var.e);
            this.c0.f(arrayList, b32Var.j0().getText(), false, 0, 0, 0L, false, 0L);
        } else {
            HashSet hashSet = this.U;
            if (hashSet.contains(ku6Var)) {
                hashSet.remove(ku6Var);
                iicVar.e = false;
                foaVar.e(false, true);
                i2 = 2;
            } else {
                if (this.Q >= 0) {
                    int size = hashSet.size();
                    int i3 = this.Q;
                    if (size >= i3) {
                        String a0 = ii6.a0(null, null, 2131747093, ii6.G(i3, "Files", new Object[0]));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getContext());
                        String M0 = ii6.M0(2131689472, null);
                        de deVar = alertDialog$Builder.a;
                        deVar.S = M0;
                        deVar.U = a0;
                        o40.v(null, 2131747473, alertDialog$Builder, null);
                        return;
                    }
                }
                iicVar.e = true;
                hashSet.add(ku6Var);
                foaVar.e(true, true);
            }
        }
        b32Var.m1(i2);
    }

    public final void f0() {
        bm.r(this.m0);
        String str = this.P;
        int i = 3;
        if (str != null && str.length() > 0 && this.P.length() < 3) {
            if (this.l0) {
                this.l0 = false;
                h0();
                return;
            }
            return;
        }
        boolean equals = TextUtils.equals(this.k0, this.P);
        ArrayList arrayList = this.a0;
        if (!equals) {
            arrayList.clear();
            this.n0 = 0;
            this.o0 = false;
        }
        if (!arrayList.isEmpty() && !this.o0) {
            if (this.l0) {
                this.l0 = false;
                h0();
                return;
            }
            return;
        }
        int i2 = this.d.N2;
        mj7 s1 = mj7.s1(i2);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
        int i3 = this.j0;
        if (i3 >= 0) {
            connectionsManager.cancelRequest(i3, true);
            this.j0 = -1;
        }
        TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal = new TLRPC.TL_messages_searchGlobal();
        tL_messages_searchGlobal.filter = new TLRPC.TL_inputMessagesFilterMusic();
        String str2 = this.P;
        this.k0 = str2;
        if (str2 == null) {
            str2 = "";
        }
        tL_messages_searchGlobal.q = str2;
        if (!arrayList.isEmpty()) {
            i = 15;
        }
        tL_messages_searchGlobal.limit = i;
        if (arrayList.size() > 0) {
            bb7 bb7Var = ((ku6) o40.h(1, arrayList)).e;
            tL_messages_searchGlobal.offset_id = bb7Var.f1();
            tL_messages_searchGlobal.offset_rate = this.n0;
            tL_messages_searchGlobal.offset_peer = s1.j1(bb7.C1(bb7Var.k.peer_id));
        } else {
            tL_messages_searchGlobal.offset_rate = 0;
            tL_messages_searchGlobal.offset_id = 0;
            tL_messages_searchGlobal.offset_peer = new TLRPC.TL_inputPeerEmpty();
        }
        this.j0 = connectionsManager.sendRequestTyped(tL_messages_searchGlobal, new tc((byte) 0), new e32(this, s1, i2, (byte) 1));
        h0();
    }

    public final void g0() {
        bm.r(this.r0);
        if (!TextUtils.isEmpty(this.P) && this.P.length() >= 3) {
            if (!TextUtils.equals(this.q0, this.P)) {
                this.b0.clear();
                this.s0 = false;
            }
            int i = this.d.N2;
            mj7 s1 = mj7.s1(i);
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
            int i2 = this.p0;
            if (i2 >= 0) {
                connectionsManager.cancelRequest(i2, true);
                this.p0 = -1;
            }
            String str = s1.n4.S.f;
            if (!TextUtils.isEmpty(str)) {
                TLRPC.User user = this.t0;
                if (user == null) {
                    TLObject c2 = s1.c2(str);
                    if (c2 instanceof TLRPC.User) {
                        user = (TLRPC.User) c2;
                    } else {
                        user = null;
                    }
                    this.t0 = user;
                }
                if (user == null) {
                    if (!this.u0 && !this.v0) {
                        this.u0 = true;
                        s1.a2().a(str, null, new ux1(this, s1, (byte) 5));
                        return;
                    }
                    return;
                }
                TLRPC.User f = glc.h(i).f();
                TLRPC.TL_messages_getInlineBotResults tL_messages_getInlineBotResults = new TLRPC.TL_messages_getInlineBotResults();
                tL_messages_getInlineBotResults.bot = s1.q1(this.t0);
                tL_messages_getInlineBotResults.peer = mj7.n1(f);
                String str2 = "";
                tL_messages_getInlineBotResults.offset = (this.b0.isEmpty() || (r4 = this.w0) == null) ? "" : "";
                String str3 = this.P;
                if (str3 != null) {
                    str2 = str3;
                }
                this.q0 = str2;
                tL_messages_getInlineBotResults.query = str2;
                this.p0 = connectionsManager.sendRequestTyped(tL_messages_getInlineBotResults, new tc((byte) 0), new e32(this, s1, i, (byte) 0));
                h0();
            }
        } else if (this.y0) {
            this.y0 = false;
            h0();
        }
    }

    @Override
    public int getCurrentItemTop() {
        int i;
        za zaVar = this.M;
        if (zaVar.getChildCount() > 0) {
            boolean z = false;
            int i2 = Integer.MAX_VALUE;
            for (int i3 = 0; i3 < zaVar.getChildCount(); i3++) {
                View childAt = zaVar.getChildAt(i3);
                int T = RecyclerView.T(childAt);
                if (T == 0) {
                    z = true;
                }
                if (T >= 0 && childAt.getTop() < i2) {
                    i2 = childAt.getTop();
                }
            }
            if (i2 != Integer.MAX_VALUE) {
                int M = (((i2 - bm.M(56.0f)) - ((int) this.O.c(0.0f))) - this.d.T.c) - bm.M(8.0f);
                if (M > 0 && z) {
                    i = M;
                } else {
                    i = 0;
                }
                on0 on0Var = this.J;
                if (M >= 0 && z) {
                    on0Var.a(false, true);
                } else {
                    on0Var.a(true, true);
                    M = i;
                }
                this.K.setTranslationY(M);
                return bm.M(12.0f) + M;
            }
        }
        return Integer.MAX_VALUE;
    }

    @Override
    public int getFirstOffset() {
        return bm.M(4.0f) + getListTopPadding();
    }

    @Override
    public int getListTopPadding() {
        return (this.M.getPaddingTop() - bm.M(56.0f)) - ((int) this.O.c(0.0f));
    }

    public ArrayList<bb7> getSelected() {
        ArrayList<bb7> arrayList = new ArrayList<>();
        Iterator it = this.U.iterator();
        while (it.hasNext()) {
            arrayList.add(((ku6) it.next()).e);
        }
        return arrayList;
    }

    @Override
    public int getSelectedItemsCount() {
        return this.U.size();
    }

    @Override
    public ArrayList<izb> getThemeDescriptions() {
        ArrayList<izb> arrayList = new ArrayList<>();
        int i = eyb.u5;
        za zaVar = this.M;
        arrayList.add(new izb(zaVar, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, i));
        arrayList.add(new izb(zaVar, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.c6));
        arrayList.add(new izb(zaVar, 0, new Class[]{View.class}, eyb.h0, (Drawable[]) null, (hzb) null, eyb.X6));
        arrayList.add(new izb(zaVar, 8192, new Class[]{foa.class}, new String[]{"checkBox"}, (Drawable[]) null, (hzb) null, eyb.c7));
        arrayList.add(new izb(zaVar, 16384, new Class[]{foa.class}, new String[]{"checkBox"}, (Drawable[]) null, (hzb) null, eyb.e7));
        arrayList.add(new izb(zaVar, 4, new Class[]{foa.class}, eyb.Z2, (Drawable[]) null, (hzb) null, eyb.A6));
        arrayList.add(new izb(zaVar, 4, new Class[]{foa.class}, eyb.a3, (Drawable[]) null, (hzb) null, eyb.t6));
        return arrayList;
    }

    public final void h0() {
        c32 c32Var = this.h0;
        bm.r(c32Var);
        bm.f3(c32Var);
    }

    @Override
    public final boolean s() {
        if (this.L.h()) {
            return true;
        }
        return false;
    }

    public void setDelegate(i32 i32Var) {
        this.c0 = i32Var;
    }

    public void setMaxSelectedFiles(int i) {
        this.Q = i;
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    public void setupBlurredSearchField(tm0 tm0Var) {
        ayb aybVar = this.c;
        t22 t22Var = this.L;
        if (t22Var != null) {
            t22Var.setupBlurredBackground(tm0Var.c(t22Var, s4e.n(aybVar), false));
        }
        rm3 rm3Var = this.O;
        if (rm3Var != null) {
            rm0 c = tm0Var.c(rm3Var, s4e.n(aybVar), false);
            c.s(bm.M(24.0f));
            c.r(bm.M(7.0f));
            rm3Var.setBlurredBackground(c);
        }
    }

    @Override
    public final void u(int i, float f, float f2, rb4 rb4Var) {
        if (i == 0) {
            this.N.setFadeAlpha(f);
        }
    }

    @Override
    public final void x() {
        D();
        b32 b32Var = this.d;
        sv7.f(b32Var.N2).n(this, sv7.h2);
        int i = b32Var.N2;
        sv7.f(i).n(this, sv7.j2);
        sv7.f(i).n(this, sv7.i2);
        sv7.f(i).n(this, sv7.X3);
    }

    @Override
    public final boolean y() {
        if (this.d0 != null && MediaController.y().H(this.d0)) {
            MediaController.y().k(true, true);
            return false;
        }
        return false;
    }

    @Override
    public final void v() {
    }

    @Override
    public final void E(float f, int i) {
    }
}
