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
import org.telegram.tlgen.TLMethod_messages_getInlineBotResults;
import org.telegram.tlgen.TLMethod_messages_searchGlobal;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class k52 extends o42 implements f38, hg4 {
    public int A0;
    public boolean B0;
    public final fp0 M;
    public final FrameLayout N;
    public final s42 O;
    public final za P;
    public final y42 Q;
    public final jq3 R;
    public String S;
    public int T;
    public boolean U;
    public boolean V;
    public ArrayList W;
    public final HashSet a0;
    public final kq7 b0;
    public final ArrayList c0;
    public final ArrayList d0;
    public final ArrayList e0;
    public h52 f0;
    public fi7 g0;
    public final boolean h0;
    public final byte i0;
    public final byte j0;
    public final b52 k0;
    public int l0;
    public int m0;
    public String n0;
    public boolean o0;
    public final b52 p0;
    public int q0;
    public boolean r0;
    public int s0;
    public String t0;
    public final b52 u0;
    public boolean v0;
    public TLRPC.User w0;
    public boolean x0;
    public boolean y0;
    public String z0;

    public k52(a52 a52Var, h8c h8cVar, Context context) {
        super(a52Var, h8cVar, context);
        FrameLayout frameLayout;
        this.M = new fp0(0, this, m93.h, 380L, false);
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
            public final k52 b;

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
                        zaVar.j3.O(true);
                        if (!canScrollVertically) {
                            zaVar.i3.g1(0, 0);
                            return;
                        } else if (i >= 0) {
                            zaVar.i3.g1(i, i2 - zaVar.getPaddingTop());
                            return;
                        } else {
                            return;
                        }
                    case 1:
                        k52 k52Var = this.b;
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
                                long e = hwc.h(k52Var.d.Q2).e();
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
                                String F = ok4.F(file);
                                TLRPC.Document document = tL_message.media.document;
                                document.id = 0L;
                                document.access_hash = 0L;
                                document.file_reference = new byte[0];
                                document.date = tL_message.date;
                                StringBuilder sb = new StringBuilder();
                                sb.append("audio/");
                                if (F.length() <= 0) {
                                    F = "mp3";
                                }
                                sb.append(F);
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
                                obj.e = new fi7(k52Var.d.Q2, tL_message, false, true);
                                y20 a = y20.a(file);
                                if (a != null && a.o != null) {
                                    int M = cn.M(44.0f);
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
                            tk4.g(e2, true);
                        }
                        cn.g3(new c12(k52Var, arrayList, (byte) 10));
                        return;
                    case 2:
                        this.b.e0();
                        return;
                    case 3:
                        this.b.f0();
                        return;
                    default:
                        k52 k52Var2 = this.b;
                        k52Var2.c0();
                        k52Var2.Q.invalidate();
                        k52Var2.d.q1(k52Var2, 0);
                        return;
                }
            }
        };
        this.m0 = -1;
        this.p0 = new Runnable(this) {
            public final k52 b;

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
                        zaVar.j3.O(true);
                        if (!canScrollVertically) {
                            zaVar.i3.g1(0, 0);
                            return;
                        } else if (i >= 0) {
                            zaVar.i3.g1(i, i2 - zaVar.getPaddingTop());
                            return;
                        } else {
                            return;
                        }
                    case 1:
                        k52 k52Var = this.b;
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
                                long e = hwc.h(k52Var.d.Q2).e();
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
                                String F = ok4.F(file);
                                TLRPC.Document document = tL_message.media.document;
                                document.id = 0L;
                                document.access_hash = 0L;
                                document.file_reference = new byte[0];
                                document.date = tL_message.date;
                                StringBuilder sb = new StringBuilder();
                                sb.append("audio/");
                                if (F.length() <= 0) {
                                    F = "mp3";
                                }
                                sb.append(F);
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
                                obj.e = new fi7(k52Var.d.Q2, tL_message, false, true);
                                y20 a = y20.a(file);
                                if (a != null && a.o != null) {
                                    int M = cn.M(44.0f);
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
                            tk4.g(e2, true);
                        }
                        cn.g3(new c12(k52Var, arrayList, (byte) 10));
                        return;
                    case 2:
                        this.b.e0();
                        return;
                    case 3:
                        this.b.f0();
                        return;
                    default:
                        k52 k52Var2 = this.b;
                        k52Var2.c0();
                        k52Var2.Q.invalidate();
                        k52Var2.d.q1(k52Var2, 0);
                        return;
                }
            }
        };
        this.s0 = -1;
        this.u0 = new Runnable(this) {
            public final k52 b;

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
                        zaVar.j3.O(true);
                        if (!canScrollVertically) {
                            zaVar.i3.g1(0, 0);
                            return;
                        } else if (i >= 0) {
                            zaVar.i3.g1(i, i2 - zaVar.getPaddingTop());
                            return;
                        } else {
                            return;
                        }
                    case 1:
                        k52 k52Var = this.b;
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
                                long e = hwc.h(k52Var.d.Q2).e();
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
                                String F = ok4.F(file);
                                TLRPC.Document document = tL_message.media.document;
                                document.id = 0L;
                                document.access_hash = 0L;
                                document.file_reference = new byte[0];
                                document.date = tL_message.date;
                                StringBuilder sb = new StringBuilder();
                                sb.append("audio/");
                                if (F.length() <= 0) {
                                    F = "mp3";
                                }
                                sb.append(F);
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
                                obj.e = new fi7(k52Var.d.Q2, tL_message, false, true);
                                y20 a = y20.a(file);
                                if (a != null && a.o != null) {
                                    int M = cn.M(44.0f);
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
                            tk4.g(e2, true);
                        }
                        cn.g3(new c12(k52Var, arrayList, (byte) 10));
                        return;
                    case 2:
                        this.b.e0();
                        return;
                    case 3:
                        this.b.f0();
                        return;
                    default:
                        k52 k52Var2 = this.b;
                        k52Var2.c0();
                        k52Var2.Q.invalidate();
                        k52Var2.d.q1(k52Var2, 0);
                        return;
                }
            }
        };
        this.A0 = -1000000000;
        j38.f(this.d.Q2).b(this, j38.h2);
        j38.f(this.d.Q2).b(this, j38.j2);
        j38.f(this.d.Q2).b(this, j38.i2);
        j38.f(this.d.Q2).b(this, j38.a4);
        this.V = true;
        Utilities.e.b(new Runnable(this) {
            public final k52 b;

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
                        zaVar.j3.O(true);
                        if (!canScrollVertically) {
                            zaVar.i3.g1(0, 0);
                            return;
                        } else if (i >= 0) {
                            zaVar.i3.g1(i, i2 - zaVar.getPaddingTop());
                            return;
                        } else {
                            return;
                        }
                    case 1:
                        k52 k52Var = this.b;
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
                                long e = hwc.h(k52Var.d.Q2).e();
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
                                String F = ok4.F(file);
                                TLRPC.Document document = tL_message.media.document;
                                document.id = 0L;
                                document.access_hash = 0L;
                                document.file_reference = new byte[0];
                                document.date = tL_message.date;
                                StringBuilder sb = new StringBuilder();
                                sb.append("audio/");
                                if (F.length() <= 0) {
                                    F = "mp3";
                                }
                                sb.append(F);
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
                                obj.e = new fi7(k52Var.d.Q2, tL_message, false, true);
                                y20 a = y20.a(file);
                                if (a != null && a.o != null) {
                                    int M = cn.M(44.0f);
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
                            tk4.g(e2, true);
                        }
                        cn.g3(new c12(k52Var, arrayList, (byte) 10));
                        return;
                    case 2:
                        this.b.e0();
                        return;
                    case 3:
                        this.b.f0();
                        return;
                    default:
                        k52 k52Var2 = this.b;
                        k52Var2.c0();
                        k52Var2.Q.invalidate();
                        k52Var2.d.q1(k52Var2, 0);
                        return;
                }
            }
        });
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.N = frameLayout2;
        s42 s42Var = new s42(this.d, h8cVar, context);
        this.O = s42Var;
        y42 y42Var = new y42(context, this.d, new e52(this));
        this.Q = y42Var;
        s42Var.setPadding(cn.M(4.0f), cn.M(4.0f), cn.M(4.0f), cn.M(4.0f));
        s42Var.r.addTextChangedListener(new d7(this, (byte) 7));
        s42Var.r.setHint(xo6.M0(2131745299, null));
        frameLayout2.addView(y42Var, mgf.g());
        FrameLayout.LayoutParams d = mgf.d(-1, 48.0f, 51, 7.0f, 8.0f, 7.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d).topMargin += this.d.W.c;
        frameLayout2.addView(s42Var, d);
        ?? jq3Var = new jq3(context);
        this.R = jq3Var;
        jq3Var.setPadding(cn.M(11.0f), cn.M(21.0f), cn.M(11.0f), cn.M(21.0f));
        jq3Var.setOnAnimatedHeightChangedListener(new Runnable(this) {
            public final k52 b;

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
                        zaVar.j3.O(true);
                        if (!canScrollVertically) {
                            zaVar.i3.g1(0, 0);
                            return;
                        } else if (i >= 0) {
                            zaVar.i3.g1(i, i2 - zaVar.getPaddingTop());
                            return;
                        } else {
                            return;
                        }
                    case 1:
                        k52 k52Var = this.b;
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
                                long e = hwc.h(k52Var.d.Q2).e();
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
                                String F = ok4.F(file);
                                TLRPC.Document document = tL_message.media.document;
                                document.id = 0L;
                                document.access_hash = 0L;
                                document.file_reference = new byte[0];
                                document.date = tL_message.date;
                                StringBuilder sb = new StringBuilder();
                                sb.append("audio/");
                                if (F.length() <= 0) {
                                    F = "mp3";
                                }
                                sb.append(F);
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
                                obj.e = new fi7(k52Var.d.Q2, tL_message, false, true);
                                y20 a = y20.a(file);
                                if (a != null && a.o != null) {
                                    int M = cn.M(44.0f);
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
                            tk4.g(e2, true);
                        }
                        cn.g3(new c12(k52Var, arrayList, (byte) 10));
                        return;
                    case 2:
                        this.b.e0();
                        return;
                    case 3:
                        this.b.f0();
                        return;
                    default:
                        k52 k52Var2 = this.b;
                        k52Var2.c0();
                        k52Var2.Q.invalidate();
                        k52Var2.d.q1(k52Var2, 0);
                        return;
                }
            }
        });
        if (a52Var.n1 != null) {
            FrameLayout frameLayout3 = new FrameLayout(context);
            jq3Var.addView(frameLayout3);
            jq3Var.j(frameLayout3, true, false);
            g52 g52Var = new g52(this, context, a52Var.n1, frameLayout2, h8cVar, frameLayout3);
            frameLayout = frameLayout2;
            frameLayout3.addView(g52Var);
            jq3Var.setCallFragmentContextView(g52Var);
        } else {
            frameLayout = frameLayout2;
        }
        FrameLayout.LayoutParams d2 = mgf.d(-1, -2.0f, 51, 0.0f, 8.0f, 0.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d2).topMargin = dg9.w(27.0f, this.d.W.c, ((ViewGroup.MarginLayoutParams) d2).topMargin);
        frameLayout.addView(jq3Var, d2);
        za zaVar = new za((k52) this, context, a52Var.Q2, new c(this, (byte) 27), new e52(this), new e52(this), h8cVar);
        this.P = zaVar;
        zaVar.j3.r = false;
        zaVar.z1();
        setBlur3Capture(zaVar);
        this.r = true;
        this.n = true;
        zaVar.setClipToPadding(false);
        zaVar.setHorizontalScrollBarEnabled(false);
        zaVar.setVerticalScrollBarEnabled(false);
        addView(zaVar, mgf.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        n9c.l(zaVar, 21, l8c.u5, h8cVar);
        zaVar.setOnScrollListener(new x(this, (byte) 18));
        addView(frameLayout, mgf.e(-1, 200, 51));
        zaVar.j3.O(false);
        c0();
        int i = this.d.Q2;
        this.b0 = new kq7(i, hwc.h(i).e());
    }

    private void setAllowNestedScrollIfShown(boolean z) {
        a52 a52Var = this.d;
        if (a52Var.K1 != this && a52Var.L1 != this) {
            return;
        }
        a52Var.M = z;
    }

    @Override
    public final void C() {
        this.a0.clear();
    }

    @Override
    public final void D() {
        if (this.g0 != null && MediaController.x().H(this.g0)) {
            MediaController.x().k(true, true);
        }
        this.g0 = null;
    }

    @Override
    public final void M(int i, int i2) {
        this.l0 = i2;
        c0();
    }

    @Override
    public final void T(o42 o42Var) {
        e0();
        this.b0.b();
        za zaVar = this.P;
        zaVar.i3.g1(0, 0);
        zaVar.j3.O(false);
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
                arrayList.add(((r17) it.next()).e);
            }
            a52 a52Var = this.d;
            return el.Y(a52Var.Q2, a52Var.j0(), a52Var.e0() + arrayList.size(), new kyc() {
                @Override
                public final void a(Object obj) {
                    k52 k52Var = k52.this;
                    h52 h52Var = k52Var.f0;
                    a52 a52Var2 = k52Var.d;
                    h52Var.f(arrayList, a52Var2.i0().getText(), z, i, i2, j, z2, ((Long) obj).longValue());
                    a52Var2.V(true);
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
        a52 a52Var = this.d;
        if (a52Var.B2.J() > cn.M(20.0f)) {
            i = cn.M(8.0f);
            setAllowNestedScrollIfShown(false);
        } else {
            boolean l = a52Var.l();
            int i2 = this.l0;
            if (l) {
                i = (int) (i2 / 3.5f);
            } else {
                i = (i2 / 5) << 1;
            }
            setAllowNestedScrollIfShown(true);
        }
        int i3 = i + a52Var.W.c;
        this.P.setPadding(0, (int) (this.R.c(0.0f) + cn.M(56.0f) + i3), 0, this.f);
    }

    public final void d0(htc htcVar, View view) {
        if (htcVar != null) {
            int i = htcVar.d;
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
        if (!(view instanceof wxa)) {
            return;
        }
        wxa wxaVar = (wxa) view;
        r17 r17Var = (r17) wxaVar.getTag();
        a52 a52Var = this.d;
        a52Var.getClass();
        int i2 = 1;
        if (a52Var.L0) {
            this.U = true;
            ArrayList arrayList = new ArrayList();
            arrayList.add(r17Var.e);
            this.f0.f(arrayList, a52Var.i0().getText(), false, 0, 0, 0L, false, 0L);
        } else {
            HashSet hashSet = this.a0;
            if (hashSet.contains(r17Var)) {
                hashSet.remove(r17Var);
                htcVar.e = false;
                wxaVar.e(false, true);
                i2 = 2;
            } else {
                if (this.T >= 0) {
                    int size = hashSet.size();
                    int i3 = this.T;
                    if (size >= i3) {
                        String a0 = xo6.a0(null, null, 2131747013, xo6.G(i3, "Files", new Object[0]));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getContext());
                        String M0 = xo6.M0(2131689472, null);
                        ef efVar = alertDialog$Builder.a;
                        efVar.V = M0;
                        efVar.X = a0;
                        y50.v(null, 2131747393, alertDialog$Builder, null);
                        return;
                    }
                }
                htcVar.e = true;
                hashSet.add(r17Var);
                wxaVar.e(true, true);
            }
        }
        a52Var.m1(i2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = j38.i2;
        int i4 = j38.j2;
        za zaVar = this.P;
        int i5 = j38.h2;
        if (i != i5 && i != i4 && i != i3) {
            if (i == j38.a4 && objArr[0] == this.b0 && zaVar != null) {
                zaVar.j3.O(true);
            }
        } else if (i != i5 && i != i3) {
            if (i == i4 && ((fi7) objArr[0]).T == 0) {
                int childCount = zaVar.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    View childAt = zaVar.getChildAt(i6);
                    if (childAt instanceof wxa) {
                        wxa wxaVar = (wxa) childAt;
                        if (wxaVar.getMessage() != null) {
                            wxaVar.g(false, true);
                        }
                    }
                }
            }
        } else {
            int childCount2 = zaVar.getChildCount();
            for (int i7 = 0; i7 < childCount2; i7++) {
                View childAt2 = zaVar.getChildAt(i7);
                if (childAt2 instanceof wxa) {
                    wxa wxaVar2 = (wxa) childAt2;
                    if (wxaVar2.getMessage() != null) {
                        wxaVar2.g(false, true);
                    }
                }
            }
        }
    }

    public final void e0() {
        cn.r(this.p0);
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
        pq7 v1 = pq7.v1(i2);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
        int i3 = this.m0;
        if (i3 >= 0) {
            connectionsManager.cancelRequest(i3, true);
            this.m0 = -1;
        }
        TLMethod_messages_searchGlobal tLMethod_messages_searchGlobal = new TLMethod_messages_searchGlobal();
        tLMethod_messages_searchGlobal.filter = new TLRPC.TL_inputMessagesFilterMusic();
        String str2 = this.S;
        this.n0 = str2;
        if (str2 == null) {
            str2 = "";
        }
        tLMethod_messages_searchGlobal.q = str2;
        if (!arrayList.isEmpty()) {
            i = 15;
        }
        tLMethod_messages_searchGlobal.limit = i;
        if (arrayList.size() > 0) {
            fi7 fi7Var = ((r17) y50.g(1, arrayList)).e;
            tLMethod_messages_searchGlobal.offset_id = fi7Var.i1();
            tLMethod_messages_searchGlobal.offset_rate = this.q0;
            tLMethod_messages_searchGlobal.offset_peer = v1.m1(fi7.F1(fi7Var.k.peer_id));
        } else {
            tLMethod_messages_searchGlobal.offset_rate = 0;
            tLMethod_messages_searchGlobal.offset_id = 0;
            tLMethod_messages_searchGlobal.offset_peer = new TLRPC.TL_inputPeerEmpty();
        }
        this.m0 = connectionsManager.sendRequestTyped(tLMethod_messages_searchGlobal, new oc((byte) 0), new d52(this, v1, i2, (byte) 1));
        g0();
    }

    public final void f0() {
        cn.r(this.u0);
        if (!TextUtils.isEmpty(this.S) && this.S.length() >= 3) {
            if (!TextUtils.equals(this.t0, this.S)) {
                this.e0.clear();
                this.v0 = false;
            }
            int i = this.d.Q2;
            pq7 v1 = pq7.v1(i);
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
            int i2 = this.s0;
            if (i2 >= 0) {
                connectionsManager.cancelRequest(i2, true);
                this.s0 = -1;
            }
            String str = v1.r4.X.f;
            if (!TextUtils.isEmpty(str)) {
                TLRPC.User user = this.w0;
                if (user == null) {
                    TLObject f2 = v1.f2(str);
                    if (f2 instanceof TLRPC.User) {
                        user = (TLRPC.User) f2;
                    } else {
                        user = null;
                    }
                    this.w0 = user;
                }
                if (user == null) {
                    if (!this.x0 && !this.y0) {
                        this.x0 = true;
                        v1.d2().a(str, null, new ww1(this, v1, (byte) 6));
                        return;
                    }
                    return;
                }
                TLRPC.User f = hwc.h(i).f();
                TLMethod_messages_getInlineBotResults tLMethod_messages_getInlineBotResults = new TLMethod_messages_getInlineBotResults();
                tLMethod_messages_getInlineBotResults.bot = v1.t1(this.w0);
                tLMethod_messages_getInlineBotResults.peer = pq7.q1(f);
                String str2 = "";
                tLMethod_messages_getInlineBotResults.offset = (this.e0.isEmpty() || (r4 = this.z0) == null) ? "" : "";
                String str3 = this.S;
                if (str3 != null) {
                    str2 = str3;
                }
                this.t0 = str2;
                tLMethod_messages_getInlineBotResults.query = str2;
                this.s0 = connectionsManager.sendRequestTyped(tLMethod_messages_getInlineBotResults, new oc((byte) 0), new d52(this, v1, i, (byte) 0));
                g0();
            }
        } else if (this.B0) {
            this.B0 = false;
            g0();
        }
    }

    public final void g0() {
        b52 b52Var = this.k0;
        cn.r(b52Var);
        cn.g3(b52Var);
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
                int M = (((i2 - cn.M(56.0f)) - ((int) this.R.c(0.0f))) - this.d.W.c) - cn.M(8.0f);
                if (M > 0 && z) {
                    i = M;
                } else {
                    i = 0;
                }
                fp0 fp0Var = this.M;
                if (M >= 0 && z) {
                    fp0Var.a(false, true);
                } else {
                    fp0Var.a(true, true);
                    M = i;
                }
                this.N.setTranslationY(M);
                return cn.M(12.0f) + M;
            }
        }
        return Integer.MAX_VALUE;
    }

    @Override
    public int getFirstOffset() {
        return cn.M(4.0f) + getListTopPadding();
    }

    @Override
    public int getListTopPadding() {
        return (this.P.getPaddingTop() - cn.M(56.0f)) - ((int) this.R.c(0.0f));
    }

    public ArrayList<fi7> getSelected() {
        ArrayList<fi7> arrayList = new ArrayList<>();
        Iterator it = this.a0.iterator();
        while (it.hasNext()) {
            arrayList.add(((r17) it.next()).e);
        }
        return arrayList;
    }

    @Override
    public int getSelectedItemsCount() {
        return this.a0.size();
    }

    @Override
    public ArrayList<p9c> getThemeDescriptions() {
        ArrayList<p9c> arrayList = new ArrayList<>();
        int i = l8c.u5;
        za zaVar = this.P;
        arrayList.add(new p9c(zaVar, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i));
        arrayList.add(new p9c(zaVar, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.c6));
        arrayList.add(new p9c(zaVar, 0, new Class[]{View.class}, l8c.h0, (Drawable[]) null, (o9c) null, l8c.X6));
        arrayList.add(new p9c(zaVar, 8192, new Class[]{wxa.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, l8c.c7));
        arrayList.add(new p9c(zaVar, 16384, new Class[]{wxa.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, l8c.e7));
        arrayList.add(new p9c(zaVar, 4, new Class[]{wxa.class}, l8c.Z2, (Drawable[]) null, (o9c) null, l8c.A6));
        arrayList.add(new p9c(zaVar, 4, new Class[]{wxa.class}, l8c.a3, (Drawable[]) null, (o9c) null, l8c.t6));
        return arrayList;
    }

    @Override
    public final boolean s() {
        if (this.O.h()) {
            return true;
        }
        return false;
    }

    public void setDelegate(h52 h52Var) {
        this.f0 = h52Var;
    }

    public void setMaxSelectedFiles(int i) {
        this.T = i;
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    public void setupBlurredSearchField(ko0 ko0Var) {
        h8c h8cVar = this.c;
        s42 s42Var = this.O;
        if (s42Var != null) {
            s42Var.setupBlurredBackground(ko0Var.c(s42Var, fie.o(h8cVar), false));
        }
        jq3 jq3Var = this.R;
        if (jq3Var != null) {
            io0 c = ko0Var.c(jq3Var, fie.o(h8cVar), false);
            c.s(cn.M(24.0f));
            c.r(cn.M(7.0f));
            jq3Var.setBlurredBackground(c);
        }
    }

    @Override
    public final void w(int i, float f, float f2, ig4 ig4Var) {
        if (i == 0) {
            this.Q.setFadeAlpha(f);
        }
    }

    @Override
    public final void x() {
        D();
        a52 a52Var = this.d;
        j38.f(a52Var.Q2).n(this, j38.h2);
        int i = a52Var.Q2;
        j38.f(i).n(this, j38.j2);
        j38.f(i).n(this, j38.i2);
        j38.f(i).n(this, j38.a4);
    }

    @Override
    public final boolean y() {
        if (this.g0 != null && MediaController.x().H(this.g0)) {
            MediaController.x().l(true, true, false, false);
        }
        return false;
    }

    @Override
    public final void u() {
    }

    @Override
    public final void v0(float f, int i) {
    }
}
