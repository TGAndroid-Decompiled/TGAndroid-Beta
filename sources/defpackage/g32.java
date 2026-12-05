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
public final class g32 extends k22 implements nt7, sa4 {
    public final dn0 J;
    public final FrameLayout K;
    public final o22 L;
    public final wa M;
    public final u22 N;
    public final ul3 O;
    public String P;
    public int Q;
    public boolean R;
    public boolean S;
    public ArrayList T;
    public final HashSet U;
    public final fh7 V;
    public final ArrayList W;
    public final ArrayList a0;
    public final ArrayList b0;
    public d32 c0;
    public e97 d0;
    public final boolean e0;
    public final byte f0;
    public final byte g0;
    public final x22 h0;
    public int i0;
    public int j0;
    public String k0;
    public boolean l0;
    public final x22 m0;
    public int n0;
    public boolean o0;
    public int p0;
    public String q0;
    public final x22 r0;
    public boolean s0;
    public TLRPC.User t0;
    public boolean u0;
    public boolean v0;
    public String w0;
    public int x0;
    public boolean y0;

    public g32(w22 w22Var, hvb hvbVar, Context context) {
        super(w22Var, hvbVar, context);
        FrameLayout frameLayout;
        this.J = new dn0(0, this, j63.h, 380L, false);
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
            public final g32 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                switch (r2) {
                    case 0:
                        wa waVar = this.b.M;
                        int i = -1;
                        boolean canScrollVertically = waVar.canScrollVertically(-1);
                        int i2 = -1;
                        int i3 = 0;
                        while (true) {
                            if (i3 < waVar.getChildCount()) {
                                View childAt = waVar.getChildAt(i3);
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
                        waVar.g3.O(true);
                        if (!canScrollVertically) {
                            waVar.f3.g1(0, 0);
                            return;
                        } else if (i >= 0) {
                            waVar.f3.g1(i, i2 - waVar.getPaddingTop());
                            return;
                        } else {
                            return;
                        }
                    case 1:
                        g32 g32Var = this.b;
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
                                long e = nic.h(g32Var.d.N2).e();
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
                                String E = ze4.E(file);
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
                                obj.e = new e97(g32Var.d.N2, tL_message, false, true);
                                f10 a = f10.a(file);
                                if (a != null && a.o != null) {
                                    int M = pl.M(44.0f);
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
                            ef4.g(e2, true);
                        }
                        pl.e3(new fz1(g32Var, arrayList, (byte) 9));
                        return;
                    case 2:
                        this.b.e0();
                        return;
                    case 3:
                        this.b.f0();
                        return;
                    default:
                        g32 g32Var2 = this.b;
                        g32Var2.c0();
                        g32Var2.N.invalidate();
                        g32Var2.d.q1(g32Var2, 0);
                        return;
                }
            }
        };
        this.j0 = -1;
        this.m0 = new Runnable(this) {
            public final g32 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                switch (r2) {
                    case 0:
                        wa waVar = this.b.M;
                        int i = -1;
                        boolean canScrollVertically = waVar.canScrollVertically(-1);
                        int i2 = -1;
                        int i3 = 0;
                        while (true) {
                            if (i3 < waVar.getChildCount()) {
                                View childAt = waVar.getChildAt(i3);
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
                        waVar.g3.O(true);
                        if (!canScrollVertically) {
                            waVar.f3.g1(0, 0);
                            return;
                        } else if (i >= 0) {
                            waVar.f3.g1(i, i2 - waVar.getPaddingTop());
                            return;
                        } else {
                            return;
                        }
                    case 1:
                        g32 g32Var = this.b;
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
                                long e = nic.h(g32Var.d.N2).e();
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
                                String E = ze4.E(file);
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
                                obj.e = new e97(g32Var.d.N2, tL_message, false, true);
                                f10 a = f10.a(file);
                                if (a != null && a.o != null) {
                                    int M = pl.M(44.0f);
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
                            ef4.g(e2, true);
                        }
                        pl.e3(new fz1(g32Var, arrayList, (byte) 9));
                        return;
                    case 2:
                        this.b.e0();
                        return;
                    case 3:
                        this.b.f0();
                        return;
                    default:
                        g32 g32Var2 = this.b;
                        g32Var2.c0();
                        g32Var2.N.invalidate();
                        g32Var2.d.q1(g32Var2, 0);
                        return;
                }
            }
        };
        this.p0 = -1;
        this.r0 = new Runnable(this) {
            public final g32 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                switch (r2) {
                    case 0:
                        wa waVar = this.b.M;
                        int i = -1;
                        boolean canScrollVertically = waVar.canScrollVertically(-1);
                        int i2 = -1;
                        int i3 = 0;
                        while (true) {
                            if (i3 < waVar.getChildCount()) {
                                View childAt = waVar.getChildAt(i3);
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
                        waVar.g3.O(true);
                        if (!canScrollVertically) {
                            waVar.f3.g1(0, 0);
                            return;
                        } else if (i >= 0) {
                            waVar.f3.g1(i, i2 - waVar.getPaddingTop());
                            return;
                        } else {
                            return;
                        }
                    case 1:
                        g32 g32Var = this.b;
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
                                long e = nic.h(g32Var.d.N2).e();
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
                                String E = ze4.E(file);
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
                                obj.e = new e97(g32Var.d.N2, tL_message, false, true);
                                f10 a = f10.a(file);
                                if (a != null && a.o != null) {
                                    int M = pl.M(44.0f);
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
                            ef4.g(e2, true);
                        }
                        pl.e3(new fz1(g32Var, arrayList, (byte) 9));
                        return;
                    case 2:
                        this.b.e0();
                        return;
                    case 3:
                        this.b.f0();
                        return;
                    default:
                        g32 g32Var2 = this.b;
                        g32Var2.c0();
                        g32Var2.N.invalidate();
                        g32Var2.d.q1(g32Var2, 0);
                        return;
                }
            }
        };
        this.x0 = -1000000000;
        rt7.f(this.d.N2).b(this, rt7.h2);
        rt7.f(this.d.N2).b(this, rt7.j2);
        rt7.f(this.d.N2).b(this, rt7.i2);
        rt7.f(this.d.N2).b(this, rt7.X3);
        this.S = true;
        Utilities.e.b(new Runnable(this) {
            public final g32 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                switch (r2) {
                    case 0:
                        wa waVar = this.b.M;
                        int i = -1;
                        boolean canScrollVertically = waVar.canScrollVertically(-1);
                        int i2 = -1;
                        int i3 = 0;
                        while (true) {
                            if (i3 < waVar.getChildCount()) {
                                View childAt = waVar.getChildAt(i3);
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
                        waVar.g3.O(true);
                        if (!canScrollVertically) {
                            waVar.f3.g1(0, 0);
                            return;
                        } else if (i >= 0) {
                            waVar.f3.g1(i, i2 - waVar.getPaddingTop());
                            return;
                        } else {
                            return;
                        }
                    case 1:
                        g32 g32Var = this.b;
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
                                long e = nic.h(g32Var.d.N2).e();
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
                                String E = ze4.E(file);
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
                                obj.e = new e97(g32Var.d.N2, tL_message, false, true);
                                f10 a = f10.a(file);
                                if (a != null && a.o != null) {
                                    int M = pl.M(44.0f);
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
                            ef4.g(e2, true);
                        }
                        pl.e3(new fz1(g32Var, arrayList, (byte) 9));
                        return;
                    case 2:
                        this.b.e0();
                        return;
                    case 3:
                        this.b.f0();
                        return;
                    default:
                        g32 g32Var2 = this.b;
                        g32Var2.c0();
                        g32Var2.N.invalidate();
                        g32Var2.d.q1(g32Var2, 0);
                        return;
                }
            }
        });
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.K = frameLayout2;
        o22 o22Var = new o22(this.d, hvbVar, context);
        this.L = o22Var;
        u22 u22Var = new u22(context, this.d, new a32(this));
        this.N = u22Var;
        o22Var.setPadding(pl.M(4.0f), pl.M(4.0f), pl.M(4.0f), pl.M(4.0f));
        o22Var.r.addTextChangedListener(new c7(this, (byte) 7));
        o22Var.r.setHint(ag6.M0(2131745412, null));
        frameLayout2.addView(u22Var, j0f.g());
        FrameLayout.LayoutParams d = j0f.d(-1, 48.0f, 51, 7.0f, 8.0f, 7.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d).topMargin += this.d.T.c;
        frameLayout2.addView(o22Var, d);
        ?? ul3Var = new ul3(context);
        this.O = ul3Var;
        ul3Var.setPadding(pl.M(11.0f), pl.M(21.0f), pl.M(11.0f), pl.M(21.0f));
        ul3Var.setOnAnimatedHeightChangedListener(new Runnable(this) {
            public final g32 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                switch (r2) {
                    case 0:
                        wa waVar = this.b.M;
                        int i = -1;
                        boolean canScrollVertically = waVar.canScrollVertically(-1);
                        int i2 = -1;
                        int i3 = 0;
                        while (true) {
                            if (i3 < waVar.getChildCount()) {
                                View childAt = waVar.getChildAt(i3);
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
                        waVar.g3.O(true);
                        if (!canScrollVertically) {
                            waVar.f3.g1(0, 0);
                            return;
                        } else if (i >= 0) {
                            waVar.f3.g1(i, i2 - waVar.getPaddingTop());
                            return;
                        } else {
                            return;
                        }
                    case 1:
                        g32 g32Var = this.b;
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
                                long e = nic.h(g32Var.d.N2).e();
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
                                String E = ze4.E(file);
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
                                obj.e = new e97(g32Var.d.N2, tL_message, false, true);
                                f10 a = f10.a(file);
                                if (a != null && a.o != null) {
                                    int M = pl.M(44.0f);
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
                            ef4.g(e2, true);
                        }
                        pl.e3(new fz1(g32Var, arrayList, (byte) 9));
                        return;
                    case 2:
                        this.b.e0();
                        return;
                    case 3:
                        this.b.f0();
                        return;
                    default:
                        g32 g32Var2 = this.b;
                        g32Var2.c0();
                        g32Var2.N.invalidate();
                        g32Var2.d.q1(g32Var2, 0);
                        return;
                }
            }
        });
        if (w22Var.k1 != null) {
            FrameLayout frameLayout3 = new FrameLayout(context);
            ul3Var.addView(frameLayout3);
            ul3Var.j(frameLayout3, true, false);
            c32 c32Var = new c32(this, context, w22Var.k1, frameLayout2, hvbVar, frameLayout3);
            frameLayout = frameLayout2;
            frameLayout3.addView(c32Var);
            ul3Var.setCallFragmentContextView(c32Var);
        } else {
            frameLayout = frameLayout2;
        }
        FrameLayout.LayoutParams d2 = j0f.d(-1, -2.0f, 51, 0.0f, 8.0f, 0.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d2).topMargin = io9.v(27.0f, this.d.T.c, ((ViewGroup.MarginLayoutParams) d2).topMargin);
        frameLayout.addView(ul3Var, d2);
        wa waVar = new wa((g32) this, context, w22Var.N2, new c(this, (byte) 27), new a32(this), new a32(this), hvbVar);
        this.M = waVar;
        waVar.g3.r = false;
        waVar.x1();
        setBlur3Capture(waVar);
        this.r = true;
        this.n = true;
        waVar.setClipToPadding(false);
        waVar.setHorizontalScrollBarEnabled(false);
        waVar.setVerticalScrollBarEnabled(false);
        addView(waVar, j0f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        jwb.l(waVar, 21, lvb.A5, hvbVar);
        waVar.setOnScrollListener(new y(this, (byte) 17));
        addView(frameLayout, j0f.e(-1, 200, 51));
        waVar.g3.O(false);
        c0();
        int i = this.d.N2;
        this.V = new fh7(i, nic.h(i).e());
    }

    private void setAllowNestedScrollIfShown(boolean z) {
        w22 w22Var = this.d;
        if (w22Var.H1 != this && w22Var.I1 != this) {
            return;
        }
        w22Var.J = z;
    }

    @Override
    public final void A(int i, float f, float f2, ta4 ta4Var) {
        if (i == 0) {
            this.N.setFadeAlpha(f);
        }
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
    public final void T(k22 k22Var) {
        e0();
        this.V.b();
        wa waVar = this.M;
        waVar.f3.g1(0, 0);
        waVar.g3.O(false);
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
                arrayList.add(((ns6) it.next()).e);
            }
            w22 w22Var = this.d;
            return rj.Y(w22Var.N2, w22Var.k0(), w22Var.f0() + arrayList.size(), new fkc() {
                @Override
                public final void a(Object obj) {
                    g32 g32Var = g32.this;
                    d32 d32Var = g32Var.c0;
                    w22 w22Var2 = g32Var.d;
                    d32Var.f(arrayList, w22Var2.j0().getText(), z, i, i2, j, z2, ((Long) obj).longValue());
                    w22Var2.W(true);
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
        w22 w22Var = this.d;
        if (w22Var.y2.R() > pl.M(20.0f)) {
            i = pl.M(8.0f);
            setAllowNestedScrollIfShown(false);
        } else {
            boolean l = w22Var.l();
            int i2 = this.i0;
            if (l) {
                i = (int) (i2 / 3.5f);
            } else {
                i = (i2 / 5) << 1;
            }
            setAllowNestedScrollIfShown(true);
        }
        int i3 = i + w22Var.T.c;
        this.M.setPadding(0, (int) (this.O.c(0.0f) + pl.M(56.0f) + i3), 0, this.f);
    }

    public final void d0(rfc rfcVar, View view) {
        if (rfcVar != null) {
            int i = rfcVar.d;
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
        if (!(view instanceof qla)) {
            return;
        }
        qla qlaVar = (qla) view;
        ns6 ns6Var = (ns6) qlaVar.getTag();
        w22 w22Var = this.d;
        w22Var.getClass();
        int i2 = 1;
        if (w22Var.I0) {
            this.R = true;
            ArrayList arrayList = new ArrayList();
            arrayList.add(ns6Var.e);
            this.c0.f(arrayList, w22Var.j0().getText(), false, 0, 0, 0L, false, 0L);
        } else {
            HashSet hashSet = this.U;
            if (hashSet.contains(ns6Var)) {
                hashSet.remove(ns6Var);
                rfcVar.e = false;
                qlaVar.e(false, true);
                i2 = 2;
            } else {
                if (this.Q >= 0) {
                    int size = hashSet.size();
                    int i3 = this.Q;
                    if (size >= i3) {
                        String a0 = ag6.a0(null, null, 2131747125, ag6.G(i3, "Files", new Object[0]));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getContext());
                        String M0 = ag6.M0(2131689472, null);
                        qd qdVar = alertDialog$Builder.a;
                        qdVar.S = M0;
                        qdVar.U = a0;
                        a10.u(null, 2131747505, alertDialog$Builder, null);
                        return;
                    }
                }
                rfcVar.e = true;
                hashSet.add(ns6Var);
                qlaVar.e(true, true);
            }
        }
        w22Var.m1(i2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = rt7.i2;
        int i4 = rt7.j2;
        wa waVar = this.M;
        int i5 = rt7.h2;
        if (i != i5 && i != i4 && i != i3) {
            if (i == rt7.X3 && objArr[0] == this.V && waVar != null) {
                waVar.g3.O(true);
            }
        } else if (i != i5 && i != i3) {
            if (i == i4 && ((e97) objArr[0]).T == 0) {
                int childCount = waVar.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    View childAt = waVar.getChildAt(i6);
                    if (childAt instanceof qla) {
                        qla qlaVar = (qla) childAt;
                        if (qlaVar.getMessage() != null) {
                            qlaVar.g(false, true);
                        }
                    }
                }
            }
        } else {
            int childCount2 = waVar.getChildCount();
            for (int i7 = 0; i7 < childCount2; i7++) {
                View childAt2 = waVar.getChildAt(i7);
                if (childAt2 instanceof qla) {
                    qla qlaVar2 = (qla) childAt2;
                    if (qlaVar2.getMessage() != null) {
                        qlaVar2.g(false, true);
                    }
                }
            }
        }
    }

    public final void e0() {
        pl.r(this.m0);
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
        kh7 s1 = kh7.s1(i2);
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
            e97 e97Var = ((ns6) a10.g(1, arrayList)).e;
            tL_messages_searchGlobal.offset_id = e97Var.f1();
            tL_messages_searchGlobal.offset_rate = this.n0;
            tL_messages_searchGlobal.offset_peer = s1.j1(e97.C1(e97Var.k.peer_id));
        } else {
            tL_messages_searchGlobal.offset_rate = 0;
            tL_messages_searchGlobal.offset_id = 0;
            tL_messages_searchGlobal.offset_peer = new TLRPC.TL_inputPeerEmpty();
        }
        this.j0 = connectionsManager.sendRequestTyped(tL_messages_searchGlobal, new qc((byte) 0), new z22(this, s1, i2, (byte) 1));
        g0();
    }

    public final void f0() {
        pl.r(this.r0);
        if (!TextUtils.isEmpty(this.P) && this.P.length() >= 3) {
            if (!TextUtils.equals(this.q0, this.P)) {
                this.b0.clear();
                this.s0 = false;
            }
            int i = this.d.N2;
            kh7 s1 = kh7.s1(i);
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
                        s1.a2().a(str, null, new ty1(this, s1, (byte) 4));
                        return;
                    }
                    return;
                }
                TLRPC.User f = nic.h(i).f();
                TLRPC.TL_messages_getInlineBotResults tL_messages_getInlineBotResults = new TLRPC.TL_messages_getInlineBotResults();
                tL_messages_getInlineBotResults.bot = s1.q1(this.t0);
                tL_messages_getInlineBotResults.peer = kh7.n1(f);
                String str2 = "";
                tL_messages_getInlineBotResults.offset = (this.b0.isEmpty() || (r4 = this.w0) == null) ? "" : "";
                String str3 = this.P;
                if (str3 != null) {
                    str2 = str3;
                }
                this.q0 = str2;
                tL_messages_getInlineBotResults.query = str2;
                this.p0 = connectionsManager.sendRequestTyped(tL_messages_getInlineBotResults, new qc((byte) 0), new z22(this, s1, i, (byte) 0));
                g0();
            }
        } else if (this.y0) {
            this.y0 = false;
            g0();
        }
    }

    public final void g0() {
        x22 x22Var = this.h0;
        pl.r(x22Var);
        pl.e3(x22Var);
    }

    @Override
    public int getCurrentItemTop() {
        int i;
        wa waVar = this.M;
        if (waVar.getChildCount() > 0) {
            boolean z = false;
            int i2 = Integer.MAX_VALUE;
            for (int i3 = 0; i3 < waVar.getChildCount(); i3++) {
                View childAt = waVar.getChildAt(i3);
                int S = RecyclerView.S(childAt);
                if (S == 0) {
                    z = true;
                }
                if (S >= 0 && childAt.getTop() < i2) {
                    i2 = childAt.getTop();
                }
            }
            if (i2 != Integer.MAX_VALUE) {
                int M = (((i2 - pl.M(56.0f)) - ((int) this.O.c(0.0f))) - this.d.T.c) - pl.M(8.0f);
                if (M > 0 && z) {
                    i = M;
                } else {
                    i = 0;
                }
                dn0 dn0Var = this.J;
                if (M >= 0 && z) {
                    dn0Var.a(false, true);
                } else {
                    dn0Var.a(true, true);
                    M = i;
                }
                this.K.setTranslationY(M);
                return pl.M(12.0f) + M;
            }
        }
        return Integer.MAX_VALUE;
    }

    @Override
    public int getFirstOffset() {
        return pl.M(4.0f) + getListTopPadding();
    }

    @Override
    public int getListTopPadding() {
        return (this.M.getPaddingTop() - pl.M(56.0f)) - ((int) this.O.c(0.0f));
    }

    public ArrayList<e97> getSelected() {
        ArrayList<e97> arrayList = new ArrayList<>();
        Iterator it = this.U.iterator();
        while (it.hasNext()) {
            arrayList.add(((ns6) it.next()).e);
        }
        return arrayList;
    }

    @Override
    public int getSelectedItemsCount() {
        return this.U.size();
    }

    @Override
    public ArrayList<lwb> getThemeDescriptions() {
        ArrayList<lwb> arrayList = new ArrayList<>();
        int i = lvb.A5;
        wa waVar = this.M;
        arrayList.add(new lwb(waVar, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i));
        arrayList.add(new lwb(waVar, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.i6));
        arrayList.add(new lwb(waVar, 0, new Class[]{View.class}, lvb.j0, (Drawable[]) null, (kwb) null, lvb.d7));
        arrayList.add(new lwb(waVar, 8192, new Class[]{qla.class}, new String[]{"checkBox"}, (Drawable[]) null, (kwb) null, lvb.i7));
        arrayList.add(new lwb(waVar, 16384, new Class[]{qla.class}, new String[]{"checkBox"}, (Drawable[]) null, (kwb) null, lvb.k7));
        arrayList.add(new lwb(waVar, 4, new Class[]{qla.class}, lvb.f3, (Drawable[]) null, (kwb) null, lvb.G6));
        arrayList.add(new lwb(waVar, 4, new Class[]{qla.class}, lvb.g3, (Drawable[]) null, (kwb) null, lvb.z6));
        return arrayList;
    }

    @Override
    public final boolean r() {
        if (this.L.h()) {
            return true;
        }
        return false;
    }

    public void setDelegate(d32 d32Var) {
        this.c0 = d32Var;
    }

    public void setMaxSelectedFiles(int i) {
        this.Q = i;
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    public void setupBlurredSearchField(jm0 jm0Var) {
        hvb hvbVar = this.c;
        o22 o22Var = this.L;
        if (o22Var != null) {
            o22Var.setupBlurredBackground(jm0Var.c(o22Var, x1e.n(hvbVar), false));
        }
        ul3 ul3Var = this.O;
        if (ul3Var != null) {
            hm0 c = jm0Var.c(ul3Var, x1e.n(hvbVar), false);
            c.s(pl.M(24.0f));
            c.r(pl.M(7.0f));
            ul3Var.setBlurredBackground(c);
        }
    }

    @Override
    public final void v() {
        C();
        w22 w22Var = this.d;
        rt7.f(w22Var.N2).n(this, rt7.h2);
        int i = w22Var.N2;
        rt7.f(i).n(this, rt7.j2);
        rt7.f(i).n(this, rt7.i2);
        rt7.f(i).n(this, rt7.X3);
    }

    @Override
    public final boolean w() {
        if (this.d0 != null && MediaController.z().H(this.d0)) {
            MediaController.z().l(true, true);
            return false;
        }
        return false;
    }

    @Override
    public final void t() {
    }

    @Override
    public final void J(float f, int i) {
    }
}
