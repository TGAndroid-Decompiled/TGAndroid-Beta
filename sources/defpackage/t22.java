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
public final class t22 extends x12 implements kr7, y94 {
    public final qm0 J;
    public final FrameLayout K;
    public final b22 L;
    public final va M;
    public final h22 N;
    public final bl3 O;
    public String P;
    public int Q;
    public boolean R;
    public boolean S;
    public ArrayList T;
    public final HashSet U;
    public final ag7 V;
    public final ArrayList W;
    public final ArrayList a0;
    public final ArrayList b0;
    public q22 c0;
    public z77 d0;
    public final boolean e0;
    public final byte f0;
    public final byte g0;
    public final k22 h0;
    public int i0;
    public int j0;
    public String k0;
    public boolean l0;
    public final k22 m0;
    public int n0;
    public boolean o0;
    public int p0;
    public String q0;
    public final k22 r0;
    public boolean s0;
    public TLRPC.User t0;
    public boolean u0;
    public boolean v0;
    public String w0;
    public int x0;
    public boolean y0;

    public t22(j22 j22Var, atb atbVar, Context context) {
        super(j22Var, atbVar, context);
        FrameLayout frameLayout;
        this.J = new qm0(0, this, q53.h, 380L, false);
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
            public final t22 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                switch (r2) {
                    case 0:
                        va vaVar = this.b.M;
                        int i = -1;
                        boolean canScrollVertically = vaVar.canScrollVertically(-1);
                        int i2 = -1;
                        int i3 = 0;
                        while (true) {
                            if (i3 < vaVar.getChildCount()) {
                                View childAt = vaVar.getChildAt(i3);
                                int S = RecyclerView.S(childAt);
                                int top = childAt.getTop();
                                if (S >= 0) {
                                    i2 = top;
                                    i = S;
                                } else {
                                    i3++;
                                    i2 = top;
                                    i = S;
                                }
                            }
                        }
                        vaVar.g3.O(true);
                        if (!canScrollVertically) {
                            vaVar.f3.g1(0, 0);
                            return;
                        } else if (i >= 0) {
                            vaVar.f3.g1(i, i2 - vaVar.getPaddingTop());
                            return;
                        } else {
                            return;
                        }
                    case 1:
                        t22 t22Var = this.b;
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
                                long e = dgc.h(t22Var.d.N2).e();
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
                                String E = ud4.E(file);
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
                                obj.e = new z77(t22Var.d.N2, tL_message, false, true);
                                r00 a = r00.a(file);
                                if (a != null && a.o != null) {
                                    int M = gl.M(44.0f);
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
                            zd4.g(e2, true);
                        }
                        gl.d3(new sy1(t22Var, arrayList, (byte) 9));
                        return;
                    case 2:
                        this.b.e0();
                        return;
                    case 3:
                        this.b.f0();
                        return;
                    default:
                        t22 t22Var2 = this.b;
                        t22Var2.c0();
                        t22Var2.N.invalidate();
                        t22Var2.d.q1(t22Var2, 0);
                        return;
                }
            }
        };
        this.j0 = -1;
        this.m0 = new Runnable(this) {
            public final t22 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                switch (r2) {
                    case 0:
                        va vaVar = this.b.M;
                        int i = -1;
                        boolean canScrollVertically = vaVar.canScrollVertically(-1);
                        int i2 = -1;
                        int i3 = 0;
                        while (true) {
                            if (i3 < vaVar.getChildCount()) {
                                View childAt = vaVar.getChildAt(i3);
                                int S = RecyclerView.S(childAt);
                                int top = childAt.getTop();
                                if (S >= 0) {
                                    i2 = top;
                                    i = S;
                                } else {
                                    i3++;
                                    i2 = top;
                                    i = S;
                                }
                            }
                        }
                        vaVar.g3.O(true);
                        if (!canScrollVertically) {
                            vaVar.f3.g1(0, 0);
                            return;
                        } else if (i >= 0) {
                            vaVar.f3.g1(i, i2 - vaVar.getPaddingTop());
                            return;
                        } else {
                            return;
                        }
                    case 1:
                        t22 t22Var = this.b;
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
                                long e = dgc.h(t22Var.d.N2).e();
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
                                String E = ud4.E(file);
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
                                obj.e = new z77(t22Var.d.N2, tL_message, false, true);
                                r00 a = r00.a(file);
                                if (a != null && a.o != null) {
                                    int M = gl.M(44.0f);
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
                            zd4.g(e2, true);
                        }
                        gl.d3(new sy1(t22Var, arrayList, (byte) 9));
                        return;
                    case 2:
                        this.b.e0();
                        return;
                    case 3:
                        this.b.f0();
                        return;
                    default:
                        t22 t22Var2 = this.b;
                        t22Var2.c0();
                        t22Var2.N.invalidate();
                        t22Var2.d.q1(t22Var2, 0);
                        return;
                }
            }
        };
        this.p0 = -1;
        this.r0 = new Runnable(this) {
            public final t22 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                switch (r2) {
                    case 0:
                        va vaVar = this.b.M;
                        int i = -1;
                        boolean canScrollVertically = vaVar.canScrollVertically(-1);
                        int i2 = -1;
                        int i3 = 0;
                        while (true) {
                            if (i3 < vaVar.getChildCount()) {
                                View childAt = vaVar.getChildAt(i3);
                                int S = RecyclerView.S(childAt);
                                int top = childAt.getTop();
                                if (S >= 0) {
                                    i2 = top;
                                    i = S;
                                } else {
                                    i3++;
                                    i2 = top;
                                    i = S;
                                }
                            }
                        }
                        vaVar.g3.O(true);
                        if (!canScrollVertically) {
                            vaVar.f3.g1(0, 0);
                            return;
                        } else if (i >= 0) {
                            vaVar.f3.g1(i, i2 - vaVar.getPaddingTop());
                            return;
                        } else {
                            return;
                        }
                    case 1:
                        t22 t22Var = this.b;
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
                                long e = dgc.h(t22Var.d.N2).e();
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
                                String E = ud4.E(file);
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
                                obj.e = new z77(t22Var.d.N2, tL_message, false, true);
                                r00 a = r00.a(file);
                                if (a != null && a.o != null) {
                                    int M = gl.M(44.0f);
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
                            zd4.g(e2, true);
                        }
                        gl.d3(new sy1(t22Var, arrayList, (byte) 9));
                        return;
                    case 2:
                        this.b.e0();
                        return;
                    case 3:
                        this.b.f0();
                        return;
                    default:
                        t22 t22Var2 = this.b;
                        t22Var2.c0();
                        t22Var2.N.invalidate();
                        t22Var2.d.q1(t22Var2, 0);
                        return;
                }
            }
        };
        this.x0 = -1000000000;
        or7.f(this.d.N2).b(this, or7.f2);
        or7.f(this.d.N2).b(this, or7.h2);
        or7.f(this.d.N2).b(this, or7.g2);
        or7.f(this.d.N2).b(this, or7.V3);
        this.S = true;
        Utilities.e.c(new Runnable(this) {
            public final t22 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                switch (r2) {
                    case 0:
                        va vaVar = this.b.M;
                        int i = -1;
                        boolean canScrollVertically = vaVar.canScrollVertically(-1);
                        int i2 = -1;
                        int i3 = 0;
                        while (true) {
                            if (i3 < vaVar.getChildCount()) {
                                View childAt = vaVar.getChildAt(i3);
                                int S = RecyclerView.S(childAt);
                                int top = childAt.getTop();
                                if (S >= 0) {
                                    i2 = top;
                                    i = S;
                                } else {
                                    i3++;
                                    i2 = top;
                                    i = S;
                                }
                            }
                        }
                        vaVar.g3.O(true);
                        if (!canScrollVertically) {
                            vaVar.f3.g1(0, 0);
                            return;
                        } else if (i >= 0) {
                            vaVar.f3.g1(i, i2 - vaVar.getPaddingTop());
                            return;
                        } else {
                            return;
                        }
                    case 1:
                        t22 t22Var = this.b;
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
                                long e = dgc.h(t22Var.d.N2).e();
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
                                String E = ud4.E(file);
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
                                obj.e = new z77(t22Var.d.N2, tL_message, false, true);
                                r00 a = r00.a(file);
                                if (a != null && a.o != null) {
                                    int M = gl.M(44.0f);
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
                            zd4.g(e2, true);
                        }
                        gl.d3(new sy1(t22Var, arrayList, (byte) 9));
                        return;
                    case 2:
                        this.b.e0();
                        return;
                    case 3:
                        this.b.f0();
                        return;
                    default:
                        t22 t22Var2 = this.b;
                        t22Var2.c0();
                        t22Var2.N.invalidate();
                        t22Var2.d.q1(t22Var2, 0);
                        return;
                }
            }
        });
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.K = frameLayout2;
        b22 b22Var = new b22(this.d, atbVar, context);
        this.L = b22Var;
        h22 h22Var = new h22(context, this.d, new n22(this));
        this.N = h22Var;
        b22Var.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
        b22Var.r.addTextChangedListener(new b7(this, (byte) 7));
        b22Var.r.setHint(ue6.M0(2131745455, null));
        frameLayout2.addView(h22Var, vxe.g());
        FrameLayout.LayoutParams d = vxe.d(-1, 48.0f, 51, 7.0f, 8.0f, 7.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d).topMargin += this.d.T.c;
        frameLayout2.addView(b22Var, d);
        ?? bl3Var = new bl3(context);
        this.O = bl3Var;
        bl3Var.setPadding(gl.M(11.0f), gl.M(21.0f), gl.M(11.0f), gl.M(21.0f));
        bl3Var.setOnAnimatedHeightChangedListener(new Runnable(this) {
            public final t22 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                switch (r2) {
                    case 0:
                        va vaVar = this.b.M;
                        int i = -1;
                        boolean canScrollVertically = vaVar.canScrollVertically(-1);
                        int i2 = -1;
                        int i3 = 0;
                        while (true) {
                            if (i3 < vaVar.getChildCount()) {
                                View childAt = vaVar.getChildAt(i3);
                                int S = RecyclerView.S(childAt);
                                int top = childAt.getTop();
                                if (S >= 0) {
                                    i2 = top;
                                    i = S;
                                } else {
                                    i3++;
                                    i2 = top;
                                    i = S;
                                }
                            }
                        }
                        vaVar.g3.O(true);
                        if (!canScrollVertically) {
                            vaVar.f3.g1(0, 0);
                            return;
                        } else if (i >= 0) {
                            vaVar.f3.g1(i, i2 - vaVar.getPaddingTop());
                            return;
                        } else {
                            return;
                        }
                    case 1:
                        t22 t22Var = this.b;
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
                                long e = dgc.h(t22Var.d.N2).e();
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
                                String E = ud4.E(file);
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
                                obj.e = new z77(t22Var.d.N2, tL_message, false, true);
                                r00 a = r00.a(file);
                                if (a != null && a.o != null) {
                                    int M = gl.M(44.0f);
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
                            zd4.g(e2, true);
                        }
                        gl.d3(new sy1(t22Var, arrayList, (byte) 9));
                        return;
                    case 2:
                        this.b.e0();
                        return;
                    case 3:
                        this.b.f0();
                        return;
                    default:
                        t22 t22Var2 = this.b;
                        t22Var2.c0();
                        t22Var2.N.invalidate();
                        t22Var2.d.q1(t22Var2, 0);
                        return;
                }
            }
        });
        if (j22Var.k1 != null) {
            FrameLayout frameLayout3 = new FrameLayout(context);
            bl3Var.addView(frameLayout3);
            bl3Var.j(frameLayout3, true, false);
            p22 p22Var = new p22(this, context, j22Var.k1, frameLayout2, atbVar, frameLayout3);
            frameLayout = frameLayout2;
            frameLayout3.addView(p22Var);
            bl3Var.setCallFragmentContextView(p22Var);
        } else {
            frameLayout = frameLayout2;
        }
        FrameLayout.LayoutParams d2 = vxe.d(-1, -2.0f, 51, 0.0f, 8.0f, 0.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d2).topMargin = nm9.v(27.0f, this.d.T.c, ((ViewGroup.MarginLayoutParams) d2).topMargin);
        frameLayout.addView(bl3Var, d2);
        va vaVar = new va((t22) this, context, j22Var.N2, new c(this, (byte) 27), new n22(this), new n22(this), atbVar);
        this.M = vaVar;
        vaVar.g3.r = false;
        vaVar.x1();
        setBlur3Capture(vaVar);
        this.r = true;
        this.n = true;
        vaVar.setClipToPadding(false);
        vaVar.setHorizontalScrollBarEnabled(false);
        vaVar.setVerticalScrollBarEnabled(false);
        addView(vaVar, vxe.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        cub.l(vaVar, 21, etb.A5, atbVar);
        vaVar.setOnScrollListener(new y(this, (byte) 17));
        addView(frameLayout, vxe.e(-1, 200, 51));
        vaVar.g3.O(false);
        c0();
        int i = this.d.N2;
        this.V = new ag7(i, dgc.h(i).e());
    }

    private void setAllowNestedScrollIfShown(boolean z) {
        j22 j22Var = this.d;
        if (j22Var.H1 != this && j22Var.I1 != this) {
            return;
        }
        j22Var.J = z;
    }

    @Override
    public final void B() {
        this.U.clear();
    }

    @Override
    public final void C() {
        if (this.d0 != null && MediaController.z().H(this.d0)) {
            MediaController.z().m(true, true, false, false);
        }
        this.d0 = null;
    }

    @Override
    public final void N(int i, int i2) {
        this.i0 = i2;
        c0();
    }

    @Override
    public final void T(x12 x12Var) {
        e0();
        this.V.b();
        va vaVar = this.M;
        vaVar.f3.g1(0, 0);
        vaVar.g3.O(false);
    }

    @Override
    public final void V() {
        this.M.C0(0);
    }

    @Override
    public final boolean W(final boolean z, final int i, final int i2, final long j, final boolean z2) {
        HashSet hashSet = this.U;
        if (hashSet.size() != 0 && this.c0 != null && !this.R) {
            this.R = true;
            final ArrayList arrayList = new ArrayList();
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                arrayList.add(((ir6) it.next()).e);
            }
            j22 j22Var = this.d;
            return ij.Y(j22Var.N2, j22Var.k0(), j22Var.f0() + arrayList.size(), new vhc() {
                @Override
                public final void a(Object obj) {
                    t22 t22Var = t22.this;
                    q22 q22Var = t22Var.c0;
                    j22 j22Var2 = t22Var.d;
                    q22Var.f(arrayList, j22Var2.j0().getText(), z, i, i2, j, z2, ((Long) obj).longValue());
                    j22Var2.W(true);
                }
            }, 0L);
        }
        return false;
    }

    @Override
    public final boolean Z() {
        return false;
    }

    public final void c0() {
        int i;
        j22 j22Var = this.d;
        if (j22Var.y2.Q() > gl.M(20.0f)) {
            i = gl.M(8.0f);
            setAllowNestedScrollIfShown(false);
        } else {
            boolean l = j22Var.l();
            int i2 = this.i0;
            if (l) {
                i = (int) (i2 / 3.5f);
            } else {
                i = (i2 / 5) << 1;
            }
            setAllowNestedScrollIfShown(true);
        }
        int i3 = i + j22Var.T.c;
        this.M.setPadding(0, (int) (this.O.c(0.0f) + gl.M(56.0f) + i3), 0, this.f);
    }

    public final void d0(hdc hdcVar, View view) {
        if (hdcVar != null) {
            int i = hdcVar.d;
            if (i == this.g0) {
                this.V.b();
                return;
            } else if (i == this.e0) {
                e0();
                return;
            } else if (i == this.f0) {
                f0();
                return;
            }
        }
        if (!(view instanceof uja)) {
            return;
        }
        uja ujaVar = (uja) view;
        ir6 ir6Var = (ir6) ujaVar.getTag();
        j22 j22Var = this.d;
        j22Var.getClass();
        int i2 = 1;
        if (j22Var.I0) {
            this.R = true;
            ArrayList arrayList = new ArrayList();
            arrayList.add(ir6Var.e);
            this.c0.f(arrayList, j22Var.j0().getText(), false, 0, 0, 0L, false, 0L);
        } else {
            HashSet hashSet = this.U;
            if (hashSet.contains(ir6Var)) {
                hashSet.remove(ir6Var);
                hdcVar.e = false;
                ujaVar.e(false, true);
                i2 = 2;
            } else {
                if (this.Q >= 0) {
                    int size = hashSet.size();
                    int i3 = this.Q;
                    if (size >= i3) {
                        String a0 = ue6.a0(null, null, 2131747165, ue6.G(i3, "Files", new Object[0]));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getContext());
                        String M0 = ue6.M0(2131689472, null);
                        hd hdVar = alertDialog$Builder.a;
                        hdVar.S = M0;
                        hdVar.U = a0;
                        m00.u(null, 2131747545, alertDialog$Builder, null);
                        return;
                    }
                }
                hdcVar.e = true;
                hashSet.add(ir6Var);
                ujaVar.e(true, true);
            }
        }
        j22Var.m1(i2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = or7.g2;
        int i4 = or7.h2;
        va vaVar = this.M;
        int i5 = or7.f2;
        if (i != i5 && i != i4 && i != i3) {
            if (i == or7.V3 && objArr[0] == this.V && vaVar != null) {
                vaVar.g3.O(true);
            }
        } else if (i != i5 && i != i3) {
            if (i == i4 && ((z77) objArr[0]).T == 0) {
                int childCount = vaVar.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    View childAt = vaVar.getChildAt(i6);
                    if (childAt instanceof uja) {
                        uja ujaVar = (uja) childAt;
                        if (ujaVar.getMessage() != null) {
                            ujaVar.g(false, true);
                        }
                    }
                }
            }
        } else {
            int childCount2 = vaVar.getChildCount();
            for (int i7 = 0; i7 < childCount2; i7++) {
                View childAt2 = vaVar.getChildAt(i7);
                if (childAt2 instanceof uja) {
                    uja ujaVar2 = (uja) childAt2;
                    if (ujaVar2.getMessage() != null) {
                        ujaVar2.g(false, true);
                    }
                }
            }
        }
    }

    public final void e0() {
        gl.r(this.m0);
        String str = this.P;
        int i = 3;
        if (str != null && str.length() > 0 && this.P.length() < 3) {
            if (this.l0) {
                this.l0 = false;
                g0();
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
                g0();
                return;
            }
            return;
        }
        int i2 = this.d.N2;
        fg7 s1 = fg7.s1(i2);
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
            z77 z77Var = ((ir6) m00.g(1, arrayList)).e;
            tL_messages_searchGlobal.offset_id = z77Var.e1();
            tL_messages_searchGlobal.offset_rate = this.n0;
            tL_messages_searchGlobal.offset_peer = s1.j1(z77.B1(z77Var.k.peer_id));
        } else {
            tL_messages_searchGlobal.offset_rate = 0;
            tL_messages_searchGlobal.offset_id = 0;
            tL_messages_searchGlobal.offset_peer = new TLRPC.TL_inputPeerEmpty();
        }
        this.j0 = connectionsManager.sendRequestTyped(tL_messages_searchGlobal, new hc((byte) 0), new m22(this, s1, i2, (byte) 1));
        g0();
    }

    public final void f0() {
        gl.r(this.r0);
        if (!TextUtils.isEmpty(this.P) && this.P.length() >= 3) {
            if (!TextUtils.equals(this.q0, this.P)) {
                this.b0.clear();
                this.s0 = false;
            }
            int i = this.d.N2;
            fg7 s1 = fg7.s1(i);
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
            int i2 = this.p0;
            if (i2 >= 0) {
                connectionsManager.cancelRequest(i2, true);
                this.p0 = -1;
            }
            String str = s1.l4.Q.f;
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
                        s1.a2().a(str, null, new gy1(this, s1, (byte) 4));
                        return;
                    }
                    return;
                }
                TLRPC.User f = dgc.h(i).f();
                TLRPC.TL_messages_getInlineBotResults tL_messages_getInlineBotResults = new TLRPC.TL_messages_getInlineBotResults();
                tL_messages_getInlineBotResults.bot = s1.q1(this.t0);
                tL_messages_getInlineBotResults.peer = fg7.n1(f);
                String str2 = "";
                tL_messages_getInlineBotResults.offset = (this.b0.isEmpty() || (r4 = this.w0) == null) ? "" : "";
                String str3 = this.P;
                if (str3 != null) {
                    str2 = str3;
                }
                this.q0 = str2;
                tL_messages_getInlineBotResults.query = str2;
                this.p0 = connectionsManager.sendRequestTyped(tL_messages_getInlineBotResults, new hc((byte) 0), new m22(this, s1, i, (byte) 0));
                g0();
            }
        } else if (this.y0) {
            this.y0 = false;
            g0();
        }
    }

    public final void g0() {
        k22 k22Var = this.h0;
        gl.r(k22Var);
        gl.d3(k22Var);
    }

    @Override
    public int getCurrentItemTop() {
        int i;
        va vaVar = this.M;
        if (vaVar.getChildCount() > 0) {
            boolean z = false;
            int i2 = Integer.MAX_VALUE;
            for (int i3 = 0; i3 < vaVar.getChildCount(); i3++) {
                View childAt = vaVar.getChildAt(i3);
                int S = RecyclerView.S(childAt);
                if (S == 0) {
                    z = true;
                }
                if (S >= 0 && childAt.getTop() < i2) {
                    i2 = childAt.getTop();
                }
            }
            if (i2 != Integer.MAX_VALUE) {
                int M = (((i2 - gl.M(56.0f)) - ((int) this.O.c(0.0f))) - this.d.T.c) - gl.M(8.0f);
                if (M > 0 && z) {
                    i = M;
                } else {
                    i = 0;
                }
                qm0 qm0Var = this.J;
                if (M >= 0 && z) {
                    qm0Var.a(false, true);
                } else {
                    qm0Var.a(true, true);
                    M = i;
                }
                this.K.setTranslationY(M);
                return gl.M(12.0f) + M;
            }
        }
        return Integer.MAX_VALUE;
    }

    @Override
    public int getFirstOffset() {
        return gl.M(4.0f) + getListTopPadding();
    }

    @Override
    public int getListTopPadding() {
        return (this.M.getPaddingTop() - gl.M(56.0f)) - ((int) this.O.c(0.0f));
    }

    public ArrayList<z77> getSelected() {
        ArrayList<z77> arrayList = new ArrayList<>();
        Iterator it = this.U.iterator();
        while (it.hasNext()) {
            arrayList.add(((ir6) it.next()).e);
        }
        return arrayList;
    }

    @Override
    public int getSelectedItemsCount() {
        return this.U.size();
    }

    @Override
    public ArrayList<eub> getThemeDescriptions() {
        ArrayList<eub> arrayList = new ArrayList<>();
        int i = etb.A5;
        va vaVar = this.M;
        arrayList.add(new eub(vaVar, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i));
        arrayList.add(new eub(vaVar, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.i6));
        arrayList.add(new eub(vaVar, 0, new Class[]{View.class}, etb.j0, (Drawable[]) null, (dub) null, etb.d7));
        arrayList.add(new eub(vaVar, 8192, new Class[]{uja.class}, new String[]{"checkBox"}, (Drawable[]) null, (dub) null, etb.i7));
        arrayList.add(new eub(vaVar, 16384, new Class[]{uja.class}, new String[]{"checkBox"}, (Drawable[]) null, (dub) null, etb.k7));
        arrayList.add(new eub(vaVar, 4, new Class[]{uja.class}, etb.f3, (Drawable[]) null, (dub) null, etb.G6));
        arrayList.add(new eub(vaVar, 4, new Class[]{uja.class}, etb.g3, (Drawable[]) null, (dub) null, etb.z6));
        return arrayList;
    }

    @Override
    public final boolean r() {
        if (this.L.h()) {
            return true;
        }
        return false;
    }

    public void setDelegate(q22 q22Var) {
        this.c0 = q22Var;
    }

    public void setMaxSelectedFiles(int i) {
        this.Q = i;
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    public void setupBlurredSearchField(wl0 wl0Var) {
        atb atbVar = this.c;
        b22 b22Var = this.L;
        if (b22Var != null) {
            b22Var.setupBlurredBackground(wl0Var.c(b22Var, izd.n(atbVar), false));
        }
        bl3 bl3Var = this.O;
        if (bl3Var != null) {
            ul0 c = wl0Var.c(bl3Var, izd.n(atbVar), false);
            c.s(gl.M(24.0f));
            c.r(gl.M(7.0f));
            bl3Var.setBlurredBackground(c);
        }
    }

    @Override
    public final void v(int i, float f, float f2, z94 z94Var) {
        if (i == 0) {
            this.N.setFadeAlpha(f);
        }
    }

    @Override
    public final void w() {
        C();
        j22 j22Var = this.d;
        or7.f(j22Var.N2).n(this, or7.f2);
        int i = j22Var.N2;
        or7.f(i).n(this, or7.h2);
        or7.f(i).n(this, or7.g2);
        or7.f(i).n(this, or7.V3);
    }

    @Override
    public final boolean x() {
        if (this.d0 != null && MediaController.z().H(this.d0)) {
            MediaController.z().m(true, true, false, false);
        }
        return false;
    }

    @Override
    public final void t() {
    }

    @Override
    public final void D(float f, int i) {
    }
}
