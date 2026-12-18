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
public final class n42 extends r32 implements r18, df4 {
    public int A0;
    public boolean B0;
    public final fo0 M;
    public final FrameLayout N;
    public final v32 O;
    public final za P;
    public final b42 Q;
    public final ep3 R;
    public String S;
    public int T;
    public boolean U;
    public boolean V;
    public ArrayList W;
    public final HashSet a0;
    public final zo7 b0;
    public final ArrayList c0;
    public final ArrayList d0;
    public final ArrayList e0;
    public k42 f0;
    public ug7 g0;
    public final boolean h0;
    public final byte i0;
    public final byte j0;
    public final e42 k0;
    public int l0;
    public int m0;
    public String n0;
    public boolean o0;
    public final e42 p0;
    public int q0;
    public boolean r0;
    public int s0;
    public String t0;
    public final e42 u0;
    public boolean v0;
    public TLRPC.User w0;
    public boolean x0;
    public boolean y0;
    public String z0;

    public n42(d42 d42Var, f6c f6cVar, Context context) {
        super(d42Var, f6cVar, context);
        FrameLayout frameLayout;
        this.M = new fo0(0, this, i83.h, 380L, false);
        this.T = -1;
        this.W = new ArrayList();
        this.a0 = new HashSet();
        this.c0 = new ArrayList();
        this.d0 = new ArrayList();
        this.e0 = new ArrayList();
        this.h0 = true;
        this.i0 = (byte) 2;
        this.j0 = (byte) 3;
        this.k0 = new Runnable(this) {
            public final n42 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                switch (r2) {
                    case 0:
                        za zaVar = this.b.P;
                        int i = -1;
                        boolean canScrollVertically = zaVar.canScrollVertically(-1);
                        int i2 = -1;
                        int i3 = 0;
                        while (true) {
                            if (i3 < zaVar.getChildCount()) {
                                View childAt = zaVar.getChildAt(i3);
                                int U = RecyclerView.U(childAt);
                                int top = childAt.getTop();
                                if (U >= 0) {
                                    i2 = top;
                                    i = U;
                                } else {
                                    i3++;
                                    i2 = top;
                                    i = U;
                                }
                            }
                        }
                        zaVar.k3.O(true);
                        if (!canScrollVertically) {
                            zaVar.j3.g1(0, 0);
                            return;
                        } else if (i >= 0) {
                            zaVar.j3.g1(i, i2 - zaVar.getPaddingTop());
                            return;
                        } else {
                            return;
                        }
                    case 1:
                        n42 n42Var = this.b;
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
                                long e = ztc.h(n42Var.d.Q2).e();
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
                                String E = kj4.E(file);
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
                                obj.e = new ug7(n42Var.d.Q2, tL_message, false, true);
                                y10 a = y10.a(file);
                                if (a != null && a.o != null) {
                                    int M = cm.M(44.0f);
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
                            pj4.g(e2, true);
                        }
                        cm.f3(new e02(n42Var, arrayList, (byte) 9));
                        return;
                    case 2:
                        this.b.e0();
                        return;
                    case 3:
                        this.b.f0();
                        return;
                    default:
                        n42 n42Var2 = this.b;
                        n42Var2.c0();
                        n42Var2.Q.invalidate();
                        n42Var2.d.q1(n42Var2, 0);
                        return;
                }
            }
        };
        this.m0 = -1;
        this.p0 = new Runnable(this) {
            public final n42 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                switch (r2) {
                    case 0:
                        za zaVar = this.b.P;
                        int i = -1;
                        boolean canScrollVertically = zaVar.canScrollVertically(-1);
                        int i2 = -1;
                        int i3 = 0;
                        while (true) {
                            if (i3 < zaVar.getChildCount()) {
                                View childAt = zaVar.getChildAt(i3);
                                int U = RecyclerView.U(childAt);
                                int top = childAt.getTop();
                                if (U >= 0) {
                                    i2 = top;
                                    i = U;
                                } else {
                                    i3++;
                                    i2 = top;
                                    i = U;
                                }
                            }
                        }
                        zaVar.k3.O(true);
                        if (!canScrollVertically) {
                            zaVar.j3.g1(0, 0);
                            return;
                        } else if (i >= 0) {
                            zaVar.j3.g1(i, i2 - zaVar.getPaddingTop());
                            return;
                        } else {
                            return;
                        }
                    case 1:
                        n42 n42Var = this.b;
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
                                long e = ztc.h(n42Var.d.Q2).e();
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
                                String E = kj4.E(file);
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
                                obj.e = new ug7(n42Var.d.Q2, tL_message, false, true);
                                y10 a = y10.a(file);
                                if (a != null && a.o != null) {
                                    int M = cm.M(44.0f);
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
                            pj4.g(e2, true);
                        }
                        cm.f3(new e02(n42Var, arrayList, (byte) 9));
                        return;
                    case 2:
                        this.b.e0();
                        return;
                    case 3:
                        this.b.f0();
                        return;
                    default:
                        n42 n42Var2 = this.b;
                        n42Var2.c0();
                        n42Var2.Q.invalidate();
                        n42Var2.d.q1(n42Var2, 0);
                        return;
                }
            }
        };
        this.s0 = -1;
        this.u0 = new Runnable(this) {
            public final n42 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                switch (r2) {
                    case 0:
                        za zaVar = this.b.P;
                        int i = -1;
                        boolean canScrollVertically = zaVar.canScrollVertically(-1);
                        int i2 = -1;
                        int i3 = 0;
                        while (true) {
                            if (i3 < zaVar.getChildCount()) {
                                View childAt = zaVar.getChildAt(i3);
                                int U = RecyclerView.U(childAt);
                                int top = childAt.getTop();
                                if (U >= 0) {
                                    i2 = top;
                                    i = U;
                                } else {
                                    i3++;
                                    i2 = top;
                                    i = U;
                                }
                            }
                        }
                        zaVar.k3.O(true);
                        if (!canScrollVertically) {
                            zaVar.j3.g1(0, 0);
                            return;
                        } else if (i >= 0) {
                            zaVar.j3.g1(i, i2 - zaVar.getPaddingTop());
                            return;
                        } else {
                            return;
                        }
                    case 1:
                        n42 n42Var = this.b;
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
                                long e = ztc.h(n42Var.d.Q2).e();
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
                                String E = kj4.E(file);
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
                                obj.e = new ug7(n42Var.d.Q2, tL_message, false, true);
                                y10 a = y10.a(file);
                                if (a != null && a.o != null) {
                                    int M = cm.M(44.0f);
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
                            pj4.g(e2, true);
                        }
                        cm.f3(new e02(n42Var, arrayList, (byte) 9));
                        return;
                    case 2:
                        this.b.e0();
                        return;
                    case 3:
                        this.b.f0();
                        return;
                    default:
                        n42 n42Var2 = this.b;
                        n42Var2.c0();
                        n42Var2.Q.invalidate();
                        n42Var2.d.q1(n42Var2, 0);
                        return;
                }
            }
        };
        this.A0 = -1000000000;
        v18.f(this.d.Q2).b(this, v18.h2);
        v18.f(this.d.Q2).b(this, v18.j2);
        v18.f(this.d.Q2).b(this, v18.i2);
        v18.f(this.d.Q2).b(this, v18.X3);
        this.V = true;
        Utilities.e.b(new Runnable(this) {
            public final n42 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                switch (r2) {
                    case 0:
                        za zaVar = this.b.P;
                        int i = -1;
                        boolean canScrollVertically = zaVar.canScrollVertically(-1);
                        int i2 = -1;
                        int i3 = 0;
                        while (true) {
                            if (i3 < zaVar.getChildCount()) {
                                View childAt = zaVar.getChildAt(i3);
                                int U = RecyclerView.U(childAt);
                                int top = childAt.getTop();
                                if (U >= 0) {
                                    i2 = top;
                                    i = U;
                                } else {
                                    i3++;
                                    i2 = top;
                                    i = U;
                                }
                            }
                        }
                        zaVar.k3.O(true);
                        if (!canScrollVertically) {
                            zaVar.j3.g1(0, 0);
                            return;
                        } else if (i >= 0) {
                            zaVar.j3.g1(i, i2 - zaVar.getPaddingTop());
                            return;
                        } else {
                            return;
                        }
                    case 1:
                        n42 n42Var = this.b;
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
                                long e = ztc.h(n42Var.d.Q2).e();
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
                                String E = kj4.E(file);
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
                                obj.e = new ug7(n42Var.d.Q2, tL_message, false, true);
                                y10 a = y10.a(file);
                                if (a != null && a.o != null) {
                                    int M = cm.M(44.0f);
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
                            pj4.g(e2, true);
                        }
                        cm.f3(new e02(n42Var, arrayList, (byte) 9));
                        return;
                    case 2:
                        this.b.e0();
                        return;
                    case 3:
                        this.b.f0();
                        return;
                    default:
                        n42 n42Var2 = this.b;
                        n42Var2.c0();
                        n42Var2.Q.invalidate();
                        n42Var2.d.q1(n42Var2, 0);
                        return;
                }
            }
        });
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.N = frameLayout2;
        v32 v32Var = new v32(this.d, f6cVar, context);
        this.O = v32Var;
        b42 b42Var = new b42(context, this.d, new h42(this));
        this.Q = b42Var;
        v32Var.setPadding(cm.M(4.0f), cm.M(4.0f), cm.M(4.0f), cm.M(4.0f));
        v32Var.r.addTextChangedListener(new d7(this, (byte) 6));
        v32Var.r.setHint(on6.M0(2131745344, null));
        frameLayout2.addView(b42Var, zdf.g());
        FrameLayout.LayoutParams d = zdf.d(-1, 48.0f, 51, 7.0f, 8.0f, 7.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d).topMargin += this.d.W.c;
        frameLayout2.addView(v32Var, d);
        ?? ep3Var = new ep3(context);
        this.R = ep3Var;
        ep3Var.setPadding(cm.M(11.0f), cm.M(21.0f), cm.M(11.0f), cm.M(21.0f));
        ep3Var.setOnAnimatedHeightChangedListener(new Runnable(this) {
            public final n42 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                switch (r2) {
                    case 0:
                        za zaVar = this.b.P;
                        int i = -1;
                        boolean canScrollVertically = zaVar.canScrollVertically(-1);
                        int i2 = -1;
                        int i3 = 0;
                        while (true) {
                            if (i3 < zaVar.getChildCount()) {
                                View childAt = zaVar.getChildAt(i3);
                                int U = RecyclerView.U(childAt);
                                int top = childAt.getTop();
                                if (U >= 0) {
                                    i2 = top;
                                    i = U;
                                } else {
                                    i3++;
                                    i2 = top;
                                    i = U;
                                }
                            }
                        }
                        zaVar.k3.O(true);
                        if (!canScrollVertically) {
                            zaVar.j3.g1(0, 0);
                            return;
                        } else if (i >= 0) {
                            zaVar.j3.g1(i, i2 - zaVar.getPaddingTop());
                            return;
                        } else {
                            return;
                        }
                    case 1:
                        n42 n42Var = this.b;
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
                                long e = ztc.h(n42Var.d.Q2).e();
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
                                String E = kj4.E(file);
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
                                obj.e = new ug7(n42Var.d.Q2, tL_message, false, true);
                                y10 a = y10.a(file);
                                if (a != null && a.o != null) {
                                    int M = cm.M(44.0f);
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
                            pj4.g(e2, true);
                        }
                        cm.f3(new e02(n42Var, arrayList, (byte) 9));
                        return;
                    case 2:
                        this.b.e0();
                        return;
                    case 3:
                        this.b.f0();
                        return;
                    default:
                        n42 n42Var2 = this.b;
                        n42Var2.c0();
                        n42Var2.Q.invalidate();
                        n42Var2.d.q1(n42Var2, 0);
                        return;
                }
            }
        });
        if (d42Var.n1 != null) {
            FrameLayout frameLayout3 = new FrameLayout(context);
            ep3Var.addView(frameLayout3);
            ep3Var.j(frameLayout3, true, false);
            j42 j42Var = new j42(this, context, d42Var.n1, frameLayout2, f6cVar, frameLayout3);
            frameLayout = frameLayout2;
            frameLayout3.addView(j42Var);
            ep3Var.setCallFragmentContextView(j42Var);
        } else {
            frameLayout = frameLayout2;
        }
        FrameLayout.LayoutParams d2 = zdf.d(-1, -2.0f, 51, 0.0f, 8.0f, 0.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d2).topMargin = le9.w(27.0f, this.d.W.c, ((ViewGroup.MarginLayoutParams) d2).topMargin);
        frameLayout.addView(ep3Var, d2);
        za zaVar = new za((n42) this, context, d42Var.Q2, new c(this, (byte) 27), new h42(this), new h42(this), f6cVar);
        this.P = zaVar;
        zaVar.k3.r = false;
        zaVar.y1();
        setBlur3Capture(zaVar);
        this.r = true;
        this.n = true;
        zaVar.setClipToPadding(false);
        zaVar.setHorizontalScrollBarEnabled(false);
        zaVar.setVerticalScrollBarEnabled(false);
        addView(zaVar, zdf.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        m7c.l(zaVar, 21, j6c.u5, f6cVar);
        zaVar.setOnScrollListener(new x(this, (byte) 17));
        addView(frameLayout, zdf.e(-1, 200, 51));
        zaVar.k3.O(false);
        c0();
        int i = this.d.Q2;
        this.b0 = new zo7(i, ztc.h(i).e());
    }

    private void setAllowNestedScrollIfShown(boolean z) {
        d42 d42Var = this.d;
        if (d42Var.K1 != this && d42Var.L1 != this) {
            return;
        }
        d42Var.M = z;
    }

    @Override
    public final void B() {
        this.a0.clear();
    }

    @Override
    public final void C() {
        if (this.g0 != null && MediaController.x().H(this.g0)) {
            MediaController.x().k(true, true);
        }
        this.g0 = null;
    }

    @Override
    public final void L(int i, float f, float f2, ef4 ef4Var) {
        if (i == 0) {
            this.Q.setFadeAlpha(f);
        }
    }

    @Override
    public final void M(int i, int i2) {
        this.l0 = i2;
        c0();
    }

    @Override
    public final void T(r32 r32Var) {
        e0();
        this.b0.b();
        za zaVar = this.P;
        zaVar.j3.g1(0, 0);
        zaVar.k3.O(false);
    }

    @Override
    public final void V() {
        this.P.E0(0);
    }

    @Override
    public final boolean W(final boolean z, final int i, final int i2, final long j, final boolean z2) {
        HashSet hashSet = this.a0;
        if (hashSet.size() != 0 && this.f0 != null && !this.U) {
            this.U = true;
            final ArrayList arrayList = new ArrayList();
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                arrayList.add(((g07) it.next()).e);
            }
            d42 d42Var = this.d;
            return ek.Y(d42Var.Q2, d42Var.j0(), d42Var.e0() + arrayList.size(), new yvc() {
                @Override
                public final void a(Object obj) {
                    n42 n42Var = n42.this;
                    k42 k42Var = n42Var.f0;
                    d42 d42Var2 = n42Var.d;
                    k42Var.f(arrayList, d42Var2.i0().getText(), z, i, i2, j, z2, ((Long) obj).longValue());
                    d42Var2.V(true);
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
        d42 d42Var = this.d;
        if (d42Var.B2.J() > cm.M(20.0f)) {
            i = cm.M(8.0f);
            setAllowNestedScrollIfShown(false);
        } else {
            boolean l = d42Var.l();
            int i2 = this.l0;
            if (l) {
                i = (int) (i2 / 3.5f);
            } else {
                i = (i2 / 5) << 1;
            }
            setAllowNestedScrollIfShown(true);
        }
        int i3 = i + d42Var.W.c;
        this.P.setPadding(0, (int) (this.R.c(0.0f) + cm.M(56.0f) + i3), 0, this.f);
    }

    public final void d0(zqc zqcVar, View view) {
        if (zqcVar != null) {
            int i = zqcVar.d;
            if (i == this.j0) {
                this.b0.b();
                return;
            } else if (i == this.h0) {
                e0();
                return;
            } else if (i == this.i0) {
                f0();
                return;
            }
        }
        if (!(view instanceof fwa)) {
            return;
        }
        fwa fwaVar = (fwa) view;
        g07 g07Var = (g07) fwaVar.getTag();
        d42 d42Var = this.d;
        d42Var.getClass();
        int i2 = 1;
        if (d42Var.L0) {
            this.U = true;
            ArrayList arrayList = new ArrayList();
            arrayList.add(g07Var.e);
            this.f0.f(arrayList, d42Var.i0().getText(), false, 0, 0, 0L, false, 0L);
        } else {
            HashSet hashSet = this.a0;
            if (hashSet.contains(g07Var)) {
                hashSet.remove(g07Var);
                zqcVar.e = false;
                fwaVar.e(false, true);
                i2 = 2;
            } else {
                if (this.T >= 0) {
                    int size = hashSet.size();
                    int i3 = this.T;
                    if (size >= i3) {
                        String a0 = on6.a0(null, null, 2131747057, on6.G(i3, "Files", new Object[0]));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getContext());
                        String M0 = on6.M0(2131689472, null);
                        ee eeVar = alertDialog$Builder.a;
                        eeVar.V = M0;
                        eeVar.X = a0;
                        y40.v(null, 2131747437, alertDialog$Builder, null);
                        return;
                    }
                }
                zqcVar.e = true;
                hashSet.add(g07Var);
                fwaVar.e(true, true);
            }
        }
        d42Var.m1(i2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = v18.i2;
        int i4 = v18.j2;
        za zaVar = this.P;
        int i5 = v18.h2;
        if (i != i5 && i != i4 && i != i3) {
            if (i == v18.X3 && objArr[0] == this.b0 && zaVar != null) {
                zaVar.k3.O(true);
            }
        } else if (i != i5 && i != i3) {
            if (i == i4 && ((ug7) objArr[0]).T == 0) {
                int childCount = zaVar.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    View childAt = zaVar.getChildAt(i6);
                    if (childAt instanceof fwa) {
                        fwa fwaVar = (fwa) childAt;
                        if (fwaVar.getMessage() != null) {
                            fwaVar.g(false, true);
                        }
                    }
                }
            }
        } else {
            int childCount2 = zaVar.getChildCount();
            for (int i7 = 0; i7 < childCount2; i7++) {
                View childAt2 = zaVar.getChildAt(i7);
                if (childAt2 instanceof fwa) {
                    fwa fwaVar2 = (fwa) childAt2;
                    if (fwaVar2.getMessage() != null) {
                        fwaVar2.g(false, true);
                    }
                }
            }
        }
    }

    public final void e0() {
        cm.r(this.p0);
        String str = this.S;
        int i = 3;
        if (str != null && str.length() > 0 && this.S.length() < 3) {
            if (this.o0) {
                this.o0 = false;
                g0();
                return;
            }
            return;
        }
        boolean equals = TextUtils.equals(this.n0, this.S);
        ArrayList arrayList = this.d0;
        if (!equals) {
            arrayList.clear();
            this.q0 = 0;
            this.r0 = false;
        }
        if (!arrayList.isEmpty() && !this.r0) {
            if (this.o0) {
                this.o0 = false;
                g0();
                return;
            }
            return;
        }
        int i2 = this.d.Q2;
        ep7 s1 = ep7.s1(i2);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
        int i3 = this.m0;
        if (i3 >= 0) {
            connectionsManager.cancelRequest(i3, true);
            this.m0 = -1;
        }
        TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal = new TLRPC.TL_messages_searchGlobal();
        tL_messages_searchGlobal.filter = new TLRPC.TL_inputMessagesFilterMusic();
        String str2 = this.S;
        this.n0 = str2;
        if (str2 == null) {
            str2 = "";
        }
        tL_messages_searchGlobal.q = str2;
        if (!arrayList.isEmpty()) {
            i = 15;
        }
        tL_messages_searchGlobal.limit = i;
        if (arrayList.size() > 0) {
            ug7 ug7Var = ((g07) y40.g(1, arrayList)).e;
            tL_messages_searchGlobal.offset_id = ug7Var.f1();
            tL_messages_searchGlobal.offset_rate = this.q0;
            tL_messages_searchGlobal.offset_peer = s1.j1(ug7.C1(ug7Var.k.peer_id));
        } else {
            tL_messages_searchGlobal.offset_rate = 0;
            tL_messages_searchGlobal.offset_id = 0;
            tL_messages_searchGlobal.offset_peer = new TLRPC.TL_inputPeerEmpty();
        }
        this.m0 = connectionsManager.sendRequestTyped(tL_messages_searchGlobal, new tc((byte) 0), new g42(this, s1, i2, (byte) 1));
        g0();
    }

    public final void f0() {
        cm.r(this.u0);
        if (!TextUtils.isEmpty(this.S) && this.S.length() >= 3) {
            if (!TextUtils.equals(this.t0, this.S)) {
                this.e0.clear();
                this.v0 = false;
            }
            int i = this.d.Q2;
            ep7 s1 = ep7.s1(i);
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
            int i2 = this.s0;
            if (i2 >= 0) {
                connectionsManager.cancelRequest(i2, true);
                this.s0 = -1;
            }
            String str = s1.q4.T.f;
            if (!TextUtils.isEmpty(str)) {
                TLRPC.User user = this.w0;
                if (user == null) {
                    TLObject c2 = s1.c2(str);
                    if (c2 instanceof TLRPC.User) {
                        user = (TLRPC.User) c2;
                    } else {
                        user = null;
                    }
                    this.w0 = user;
                }
                if (user == null) {
                    if (!this.x0 && !this.y0) {
                        this.x0 = true;
                        s1.a2().a(str, null, new py1(this, s1, (byte) 5));
                        return;
                    }
                    return;
                }
                TLRPC.User f = ztc.h(i).f();
                TLRPC.TL_messages_getInlineBotResults tL_messages_getInlineBotResults = new TLRPC.TL_messages_getInlineBotResults();
                tL_messages_getInlineBotResults.bot = s1.q1(this.w0);
                tL_messages_getInlineBotResults.peer = ep7.n1(f);
                String str2 = "";
                tL_messages_getInlineBotResults.offset = (this.e0.isEmpty() || (r4 = this.z0) == null) ? "" : "";
                String str3 = this.S;
                if (str3 != null) {
                    str2 = str3;
                }
                this.t0 = str2;
                tL_messages_getInlineBotResults.query = str2;
                this.s0 = connectionsManager.sendRequestTyped(tL_messages_getInlineBotResults, new tc((byte) 0), new g42(this, s1, i, (byte) 0));
                g0();
            }
        } else if (this.B0) {
            this.B0 = false;
            g0();
        }
    }

    public final void g0() {
        e42 e42Var = this.k0;
        cm.r(e42Var);
        cm.f3(e42Var);
    }

    @Override
    public int getCurrentItemTop() {
        int i;
        za zaVar = this.P;
        if (zaVar.getChildCount() > 0) {
            boolean z = false;
            int i2 = Integer.MAX_VALUE;
            for (int i3 = 0; i3 < zaVar.getChildCount(); i3++) {
                View childAt = zaVar.getChildAt(i3);
                int U = RecyclerView.U(childAt);
                if (U == 0) {
                    z = true;
                }
                if (U >= 0 && childAt.getTop() < i2) {
                    i2 = childAt.getTop();
                }
            }
            if (i2 != Integer.MAX_VALUE) {
                int M = (((i2 - cm.M(56.0f)) - ((int) this.R.c(0.0f))) - this.d.W.c) - cm.M(8.0f);
                if (M > 0 && z) {
                    i = M;
                } else {
                    i = 0;
                }
                fo0 fo0Var = this.M;
                if (M >= 0 && z) {
                    fo0Var.a(false, true);
                } else {
                    fo0Var.a(true, true);
                    M = i;
                }
                this.N.setTranslationY(M);
                return cm.M(12.0f) + M;
            }
        }
        return Integer.MAX_VALUE;
    }

    @Override
    public int getFirstOffset() {
        return cm.M(4.0f) + getListTopPadding();
    }

    @Override
    public int getListTopPadding() {
        return (this.P.getPaddingTop() - cm.M(56.0f)) - ((int) this.R.c(0.0f));
    }

    public ArrayList<ug7> getSelected() {
        ArrayList<ug7> arrayList = new ArrayList<>();
        Iterator it = this.a0.iterator();
        while (it.hasNext()) {
            arrayList.add(((g07) it.next()).e);
        }
        return arrayList;
    }

    @Override
    public int getSelectedItemsCount() {
        return this.a0.size();
    }

    @Override
    public ArrayList<o7c> getThemeDescriptions() {
        ArrayList<o7c> arrayList = new ArrayList<>();
        int i = j6c.u5;
        za zaVar = this.P;
        arrayList.add(new o7c(zaVar, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i));
        arrayList.add(new o7c(zaVar, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.c6));
        arrayList.add(new o7c(zaVar, 0, new Class[]{View.class}, j6c.h0, (Drawable[]) null, (n7c) null, j6c.X6));
        arrayList.add(new o7c(zaVar, 8192, new Class[]{fwa.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, j6c.c7));
        arrayList.add(new o7c(zaVar, 16384, new Class[]{fwa.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, j6c.e7));
        arrayList.add(new o7c(zaVar, 4, new Class[]{fwa.class}, j6c.Z2, (Drawable[]) null, (n7c) null, j6c.A6));
        arrayList.add(new o7c(zaVar, 4, new Class[]{fwa.class}, j6c.a3, (Drawable[]) null, (n7c) null, j6c.t6));
        return arrayList;
    }

    @Override
    public final boolean s() {
        if (this.O.h()) {
            return true;
        }
        return false;
    }

    public void setDelegate(k42 k42Var) {
        this.f0 = k42Var;
    }

    public void setMaxSelectedFiles(int i) {
        this.T = i;
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    public void setupBlurredSearchField(jn0 jn0Var) {
        f6c f6cVar = this.c;
        v32 v32Var = this.O;
        if (v32Var != null) {
            v32Var.setupBlurredBackground(jn0Var.c(v32Var, pfe.n(f6cVar), false));
        }
        ep3 ep3Var = this.R;
        if (ep3Var != null) {
            hn0 c = jn0Var.c(ep3Var, pfe.n(f6cVar), false);
            c.s(cm.M(24.0f));
            c.r(cm.M(7.0f));
            ep3Var.setBlurredBackground(c);
        }
    }

    @Override
    public final void w() {
        C();
        d42 d42Var = this.d;
        v18.f(d42Var.Q2).n(this, v18.h2);
        int i = d42Var.Q2;
        v18.f(i).n(this, v18.j2);
        v18.f(i).n(this, v18.i2);
        v18.f(i).n(this, v18.X3);
    }

    @Override
    public final boolean x() {
        if (this.g0 != null && MediaController.x().H(this.g0)) {
            MediaController.x().k(true, true);
            return false;
        }
        return false;
    }

    @Override
    public final void u() {
    }

    @Override
    public final void z0(float f, int i) {
    }
}
