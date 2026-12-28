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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class f32 extends j22 implements uv7, kc4 {
    public int A0;
    public boolean B0;
    public final fo0 M;
    public final FrameLayout N;
    public final n22 O;
    public final xa P;
    public final t22 Q;
    public final cn3 R;
    public String S;
    public int T;
    public boolean U;
    public boolean V;
    public ArrayList W;
    public final HashSet a0;
    public final bj7 b0;
    public final ArrayList c0;
    public final ArrayList d0;
    public final ArrayList e0;
    public c32 f0;
    public xa7 g0;
    public final boolean h0;
    public final byte i0;
    public final byte j0;
    public final w22 k0;
    public int l0;
    public int m0;
    public String n0;
    public boolean o0;
    public final w22 p0;
    public int q0;
    public boolean r0;
    public int s0;
    public String t0;
    public final w22 u0;
    public boolean v0;
    public qzc w0;
    public boolean x0;
    public boolean y0;
    public String z0;

    public f32(v22 v22Var, wie wieVar, Context context) {
        super(v22Var, wieVar, context);
        FrameLayout frameLayout;
        this.M = new fo0(0, this, h63.h, 380L, false);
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
            public final f32 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                switch (r2) {
                    case 0:
                        xa xaVar = this.b.P;
                        int i = -1;
                        boolean canScrollVertically = xaVar.canScrollVertically(-1);
                        int i2 = -1;
                        int i3 = 0;
                        while (true) {
                            if (i3 < xaVar.getChildCount()) {
                                View childAt = xaVar.getChildAt(i3);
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
                        xaVar.j3.O(true);
                        if (!canScrollVertically) {
                            xaVar.i3.g1(0, 0);
                            return;
                        } else if (i >= 0) {
                            xaVar.i3.g1(i, i2 - xaVar.getPaddingTop());
                            return;
                        } else {
                            return;
                        }
                    case 1:
                        f32 f32Var = this.b;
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
                                tL_message.peer_id = new TLObject();
                                ?? tLObject = new TLObject();
                                tL_message.from_id = tLObject;
                                cic cicVar = tL_message.peer_id;
                                long e = b6f.h(f32Var.d.Q2).e();
                                tLObject.user_id = e;
                                cicVar.user_id = e;
                                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                tL_message.message = "";
                                tL_message.attachPath = obj.d;
                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                tL_message.media = tL_messageMediaDocument;
                                tL_messageMediaDocument.flags |= 3;
                                tL_messageMediaDocument.document = new TLRPC.TL_document();
                                tL_message.flags |= 768;
                                String F = og4.F(file);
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
                                obj.e = new xa7(f32Var.d.Q2, tL_message, false, true);
                                h20 a = h20.a(file);
                                if (a != null && a.o != null) {
                                    int M = nm.M(44.0f);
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
                            tg4.g(e2, true);
                        }
                        nm.h3(new az1(f32Var, arrayList, (byte) 10));
                        return;
                    case 2:
                        this.b.f0();
                        return;
                    case 3:
                        this.b.g0();
                        return;
                    default:
                        f32 f32Var2 = this.b;
                        f32Var2.d0();
                        f32Var2.Q.invalidate();
                        f32Var2.d.q1(f32Var2, 0);
                        return;
                }
            }
        };
        this.m0 = -1;
        this.p0 = new Runnable(this) {
            public final f32 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                switch (r2) {
                    case 0:
                        xa xaVar = this.b.P;
                        int i = -1;
                        boolean canScrollVertically = xaVar.canScrollVertically(-1);
                        int i2 = -1;
                        int i3 = 0;
                        while (true) {
                            if (i3 < xaVar.getChildCount()) {
                                View childAt = xaVar.getChildAt(i3);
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
                        xaVar.j3.O(true);
                        if (!canScrollVertically) {
                            xaVar.i3.g1(0, 0);
                            return;
                        } else if (i >= 0) {
                            xaVar.i3.g1(i, i2 - xaVar.getPaddingTop());
                            return;
                        } else {
                            return;
                        }
                    case 1:
                        f32 f32Var = this.b;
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
                                tL_message.peer_id = new TLObject();
                                ?? tLObject = new TLObject();
                                tL_message.from_id = tLObject;
                                cic cicVar = tL_message.peer_id;
                                long e = b6f.h(f32Var.d.Q2).e();
                                tLObject.user_id = e;
                                cicVar.user_id = e;
                                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                tL_message.message = "";
                                tL_message.attachPath = obj.d;
                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                tL_message.media = tL_messageMediaDocument;
                                tL_messageMediaDocument.flags |= 3;
                                tL_messageMediaDocument.document = new TLRPC.TL_document();
                                tL_message.flags |= 768;
                                String F = og4.F(file);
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
                                obj.e = new xa7(f32Var.d.Q2, tL_message, false, true);
                                h20 a = h20.a(file);
                                if (a != null && a.o != null) {
                                    int M = nm.M(44.0f);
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
                            tg4.g(e2, true);
                        }
                        nm.h3(new az1(f32Var, arrayList, (byte) 10));
                        return;
                    case 2:
                        this.b.f0();
                        return;
                    case 3:
                        this.b.g0();
                        return;
                    default:
                        f32 f32Var2 = this.b;
                        f32Var2.d0();
                        f32Var2.Q.invalidate();
                        f32Var2.d.q1(f32Var2, 0);
                        return;
                }
            }
        };
        this.s0 = -1;
        this.u0 = new Runnable(this) {
            public final f32 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                switch (r2) {
                    case 0:
                        xa xaVar = this.b.P;
                        int i = -1;
                        boolean canScrollVertically = xaVar.canScrollVertically(-1);
                        int i2 = -1;
                        int i3 = 0;
                        while (true) {
                            if (i3 < xaVar.getChildCount()) {
                                View childAt = xaVar.getChildAt(i3);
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
                        xaVar.j3.O(true);
                        if (!canScrollVertically) {
                            xaVar.i3.g1(0, 0);
                            return;
                        } else if (i >= 0) {
                            xaVar.i3.g1(i, i2 - xaVar.getPaddingTop());
                            return;
                        } else {
                            return;
                        }
                    case 1:
                        f32 f32Var = this.b;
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
                                tL_message.peer_id = new TLObject();
                                ?? tLObject = new TLObject();
                                tL_message.from_id = tLObject;
                                cic cicVar = tL_message.peer_id;
                                long e = b6f.h(f32Var.d.Q2).e();
                                tLObject.user_id = e;
                                cicVar.user_id = e;
                                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                tL_message.message = "";
                                tL_message.attachPath = obj.d;
                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                tL_message.media = tL_messageMediaDocument;
                                tL_messageMediaDocument.flags |= 3;
                                tL_messageMediaDocument.document = new TLRPC.TL_document();
                                tL_message.flags |= 768;
                                String F = og4.F(file);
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
                                obj.e = new xa7(f32Var.d.Q2, tL_message, false, true);
                                h20 a = h20.a(file);
                                if (a != null && a.o != null) {
                                    int M = nm.M(44.0f);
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
                            tg4.g(e2, true);
                        }
                        nm.h3(new az1(f32Var, arrayList, (byte) 10));
                        return;
                    case 2:
                        this.b.f0();
                        return;
                    case 3:
                        this.b.g0();
                        return;
                    default:
                        f32 f32Var2 = this.b;
                        f32Var2.d0();
                        f32Var2.Q.invalidate();
                        f32Var2.d.q1(f32Var2, 0);
                        return;
                }
            }
        };
        this.A0 = -1000000000;
        yv7.f(this.d.Q2).b(this, yv7.h2);
        yv7.f(this.d.Q2).b(this, yv7.j2);
        yv7.f(this.d.Q2).b(this, yv7.i2);
        yv7.f(this.d.Q2).b(this, yv7.a4);
        this.V = true;
        Utilities.e.b(new Runnable(this) {
            public final f32 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                switch (r2) {
                    case 0:
                        xa xaVar = this.b.P;
                        int i = -1;
                        boolean canScrollVertically = xaVar.canScrollVertically(-1);
                        int i2 = -1;
                        int i3 = 0;
                        while (true) {
                            if (i3 < xaVar.getChildCount()) {
                                View childAt = xaVar.getChildAt(i3);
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
                        xaVar.j3.O(true);
                        if (!canScrollVertically) {
                            xaVar.i3.g1(0, 0);
                            return;
                        } else if (i >= 0) {
                            xaVar.i3.g1(i, i2 - xaVar.getPaddingTop());
                            return;
                        } else {
                            return;
                        }
                    case 1:
                        f32 f32Var = this.b;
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
                                tL_message.peer_id = new TLObject();
                                ?? tLObject = new TLObject();
                                tL_message.from_id = tLObject;
                                cic cicVar = tL_message.peer_id;
                                long e = b6f.h(f32Var.d.Q2).e();
                                tLObject.user_id = e;
                                cicVar.user_id = e;
                                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                tL_message.message = "";
                                tL_message.attachPath = obj.d;
                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                tL_message.media = tL_messageMediaDocument;
                                tL_messageMediaDocument.flags |= 3;
                                tL_messageMediaDocument.document = new TLRPC.TL_document();
                                tL_message.flags |= 768;
                                String F = og4.F(file);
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
                                obj.e = new xa7(f32Var.d.Q2, tL_message, false, true);
                                h20 a = h20.a(file);
                                if (a != null && a.o != null) {
                                    int M = nm.M(44.0f);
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
                            tg4.g(e2, true);
                        }
                        nm.h3(new az1(f32Var, arrayList, (byte) 10));
                        return;
                    case 2:
                        this.b.f0();
                        return;
                    case 3:
                        this.b.g0();
                        return;
                    default:
                        f32 f32Var2 = this.b;
                        f32Var2.d0();
                        f32Var2.Q.invalidate();
                        f32Var2.d.q1(f32Var2, 0);
                        return;
                }
            }
        });
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.N = frameLayout2;
        n22 n22Var = new n22(this.d, wieVar, context);
        this.O = n22Var;
        t22 t22Var = new t22(context, this.d, new z22(this));
        this.Q = t22Var;
        n22Var.setPadding(nm.M(4.0f), nm.M(4.0f), nm.M(4.0f), nm.M(4.0f));
        n22Var.r.addTextChangedListener(new u(this, (byte) 9));
        n22Var.r.setHint(ki6.M0(2131745302, null));
        frameLayout2.addView(t22Var, nqh.g());
        FrameLayout.LayoutParams d = nqh.d(-1, 48.0f, 51, 7.0f, 8.0f, 7.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d).topMargin += this.d.W.c;
        frameLayout2.addView(n22Var, d);
        ?? cn3Var = new cn3(context);
        this.R = cn3Var;
        cn3Var.setPadding(nm.M(11.0f), nm.M(21.0f), nm.M(11.0f), nm.M(21.0f));
        cn3Var.setOnAnimatedHeightChangedListener(new Runnable(this) {
            public final f32 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                switch (r2) {
                    case 0:
                        xa xaVar = this.b.P;
                        int i = -1;
                        boolean canScrollVertically = xaVar.canScrollVertically(-1);
                        int i2 = -1;
                        int i3 = 0;
                        while (true) {
                            if (i3 < xaVar.getChildCount()) {
                                View childAt = xaVar.getChildAt(i3);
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
                        xaVar.j3.O(true);
                        if (!canScrollVertically) {
                            xaVar.i3.g1(0, 0);
                            return;
                        } else if (i >= 0) {
                            xaVar.i3.g1(i, i2 - xaVar.getPaddingTop());
                            return;
                        } else {
                            return;
                        }
                    case 1:
                        f32 f32Var = this.b;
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
                                tL_message.peer_id = new TLObject();
                                ?? tLObject = new TLObject();
                                tL_message.from_id = tLObject;
                                cic cicVar = tL_message.peer_id;
                                long e = b6f.h(f32Var.d.Q2).e();
                                tLObject.user_id = e;
                                cicVar.user_id = e;
                                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                tL_message.message = "";
                                tL_message.attachPath = obj.d;
                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                tL_message.media = tL_messageMediaDocument;
                                tL_messageMediaDocument.flags |= 3;
                                tL_messageMediaDocument.document = new TLRPC.TL_document();
                                tL_message.flags |= 768;
                                String F = og4.F(file);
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
                                obj.e = new xa7(f32Var.d.Q2, tL_message, false, true);
                                h20 a = h20.a(file);
                                if (a != null && a.o != null) {
                                    int M = nm.M(44.0f);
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
                            tg4.g(e2, true);
                        }
                        nm.h3(new az1(f32Var, arrayList, (byte) 10));
                        return;
                    case 2:
                        this.b.f0();
                        return;
                    case 3:
                        this.b.g0();
                        return;
                    default:
                        f32 f32Var2 = this.b;
                        f32Var2.d0();
                        f32Var2.Q.invalidate();
                        f32Var2.d.q1(f32Var2, 0);
                        return;
                }
            }
        });
        if (v22Var.n1 != null) {
            FrameLayout frameLayout3 = new FrameLayout(context);
            cn3Var.addView(frameLayout3);
            cn3Var.j(frameLayout3, true, false);
            b32 b32Var = new b32(this, context, v22Var.n1, frameLayout2, wieVar, frameLayout3);
            frameLayout = frameLayout2;
            frameLayout3.addView(b32Var);
            cn3Var.setCallFragmentContextView(b32Var);
        } else {
            frameLayout = frameLayout2;
        }
        FrameLayout.LayoutParams d2 = nqh.d(-1, -2.0f, 51, 0.0f, 8.0f, 0.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d2).topMargin = g59.v(27.0f, this.d.W.c, ((ViewGroup.MarginLayoutParams) d2).topMargin);
        frameLayout.addView(cn3Var, d2);
        xa xaVar = new xa((f32) this, context, v22Var.Q2, new d(this, (byte) 27), new z22(this), new z22(this), wieVar);
        this.P = xaVar;
        xaVar.j3.r = false;
        xaVar.z1();
        setBlur3Capture(xaVar);
        this.r = true;
        this.n = true;
        xaVar.setClipToPadding(false);
        xaVar.setHorizontalScrollBarEnabled(false);
        xaVar.setVerticalScrollBarEnabled(false);
        addView(xaVar, nqh.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        cke.l(xaVar, 21, aje.u5, wieVar);
        xaVar.setOnScrollListener(new x(this, (byte) 18));
        addView(frameLayout, nqh.e(-1, 200, 51));
        xaVar.j3.O(false);
        d0();
        int i = this.d.Q2;
        this.b0 = new bj7(i, b6f.h(i).e());
    }

    private void setAllowNestedScrollIfShown(boolean z) {
        v22 v22Var = this.d;
        if (v22Var.K1 != this && v22Var.L1 != this) {
            return;
        }
        v22Var.M = z;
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
    public final void G(int i, float f, float f2, lc4 lc4Var) {
        if (i == 0) {
            this.Q.setFadeAlpha(f);
        }
    }

    @Override
    public final void M(int i, int i2) {
        this.l0 = i2;
        d0();
    }

    @Override
    public final void T(j22 j22Var) {
        f0();
        this.b0.b();
        xa xaVar = this.P;
        xaVar.i3.g1(0, 0);
        xaVar.j3.O(false);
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
                arrayList.add(((mu6) it.next()).e);
            }
            v22 v22Var = this.d;
            return qk.Y(v22Var.Q2, v22Var.k0(), v22Var.f0() + arrayList.size(), new d8f() {
                @Override
                public final void a(Object obj) {
                    f32 f32Var = f32.this;
                    c32 c32Var = f32Var.f0;
                    v22 v22Var2 = f32Var.d;
                    c32Var.d(arrayList, v22Var2.j0().getText(), z, i, i2, j, z2, ((Long) obj).longValue());
                    v22Var2.V(true);
                }
            }, 0L);
        }
        return false;
    }

    @Override
    public final boolean Z() {
        return false;
    }

    public final void d0() {
        int i;
        v22 v22Var = this.d;
        if (v22Var.B2.J() > nm.M(20.0f)) {
            i = nm.M(8.0f);
            setAllowNestedScrollIfShown(false);
        } else {
            boolean l = v22Var.l();
            int i2 = this.l0;
            if (l) {
                i = (int) (i2 / 3.5f);
            } else {
                i = (i2 / 5) << 1;
            }
            setAllowNestedScrollIfShown(true);
        }
        int i3 = i + v22Var.W.c;
        this.P.setPadding(0, (int) (this.R.c(0.0f) + nm.M(56.0f) + i3), 0, this.f);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = yv7.i2;
        int i4 = yv7.j2;
        xa xaVar = this.P;
        int i5 = yv7.h2;
        if (i != i5 && i != i4 && i != i3) {
            if (i == yv7.a4 && objArr[0] == this.b0 && xaVar != null) {
                xaVar.j3.O(true);
            }
        } else if (i != i5 && i != i3) {
            if (i == i4 && ((xa7) objArr[0]).T == 0) {
                int childCount = xaVar.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    View childAt = xaVar.getChildAt(i6);
                    if (childAt instanceof dna) {
                        dna dnaVar = (dna) childAt;
                        if (dnaVar.getMessage() != null) {
                            dnaVar.g(false, true);
                        }
                    }
                }
            }
        } else {
            int childCount2 = xaVar.getChildCount();
            for (int i7 = 0; i7 < childCount2; i7++) {
                View childAt2 = xaVar.getChildAt(i7);
                if (childAt2 instanceof dna) {
                    dna dnaVar2 = (dna) childAt2;
                    if (dnaVar2.getMessage() != null) {
                        dnaVar2.g(false, true);
                    }
                }
            }
        }
    }

    public final void e0(d3f d3fVar, View view) {
        if (d3fVar != null) {
            int i = d3fVar.d;
            if (i == this.j0) {
                this.b0.b();
                return;
            } else if (i == this.h0) {
                f0();
                return;
            } else if (i == this.i0) {
                g0();
                return;
            }
        }
        if (!(view instanceof dna)) {
            return;
        }
        dna dnaVar = (dna) view;
        mu6 mu6Var = (mu6) dnaVar.getTag();
        v22 v22Var = this.d;
        v22Var.getClass();
        int i2 = 1;
        if (v22Var.L0) {
            this.U = true;
            ArrayList arrayList = new ArrayList();
            arrayList.add(mu6Var.e);
            this.f0.d(arrayList, v22Var.j0().getText(), false, 0, 0, 0L, false, 0L);
        } else {
            HashSet hashSet = this.a0;
            if (hashSet.contains(mu6Var)) {
                hashSet.remove(mu6Var);
                d3fVar.e = false;
                dnaVar.e(false, true);
                i2 = 2;
            } else {
                if (this.T >= 0) {
                    int size = hashSet.size();
                    int i3 = this.T;
                    if (size >= i3) {
                        String a0 = ki6.a0(null, null, 2131747016, ki6.G(i3, "Files", new Object[0]));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getContext());
                        String M0 = ki6.M0(2131689472, null);
                        ze zeVar = alertDialog$Builder.a;
                        zeVar.V = M0;
                        zeVar.X = a0;
                        h50.v(null, 2131747396, alertDialog$Builder, null);
                        return;
                    }
                }
                d3fVar.e = true;
                hashSet.add(mu6Var);
                dnaVar.e(true, true);
            }
        }
        v22Var.m1(i2);
    }

    public final void f0() {
        nm.r(this.p0);
        String str = this.S;
        int i = 3;
        if (str != null && str.length() > 0 && this.S.length() < 3) {
            if (this.o0) {
                this.o0 = false;
                h0();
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
                h0();
                return;
            }
            return;
        }
        int i2 = this.d.Q2;
        gj7 w1 = gj7.w1(i2);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
        int i3 = this.m0;
        if (i3 >= 0) {
            connectionsManager.cancelRequest(i3, true);
            this.m0 = -1;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.filter = new TLObject();
        String str2 = this.S;
        this.n0 = str2;
        if (str2 == null) {
            str2 = "";
        }
        tLMethod.q = str2;
        if (!arrayList.isEmpty()) {
            i = 15;
        }
        tLMethod.limit = i;
        if (arrayList.size() > 0) {
            xa7 xa7Var = ((mu6) h50.g(1, arrayList)).e;
            tLMethod.offset_id = xa7Var.j1();
            tLMethod.offset_rate = this.q0;
            tLMethod.offset_peer = w1.n1(xa7.G1(xa7Var.k.peer_id));
        } else {
            tLMethod.offset_rate = 0;
            tLMethod.offset_id = 0;
            tLMethod.offset_peer = new TLObject();
        }
        this.m0 = connectionsManager.sendRequestTyped(tLMethod, new lc((byte) 0), new y22(this, w1, i2, (byte) 1));
        h0();
    }

    public final void g0() {
        nm.r(this.u0);
        if (!TextUtils.isEmpty(this.S) && this.S.length() >= 3) {
            if (!TextUtils.equals(this.t0, this.S)) {
                this.e0.clear();
                this.v0 = false;
            }
            int i = this.d.Q2;
            gj7 w1 = gj7.w1(i);
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
            int i2 = this.s0;
            if (i2 >= 0) {
                connectionsManager.cancelRequest(i2, true);
                this.s0 = -1;
            }
            String str = (String) w1.r4.W.g;
            if (!TextUtils.isEmpty(str)) {
                qzc qzcVar = this.w0;
                if (qzcVar == null) {
                    TLObject g2 = w1.g2(str);
                    if (g2 instanceof qzc) {
                        qzcVar = (qzc) g2;
                    } else {
                        qzcVar = null;
                    }
                    this.w0 = qzcVar;
                }
                if (qzcVar == null) {
                    if (!this.x0 && !this.y0) {
                        this.x0 = true;
                        w1.e2().a(str, null, new av1(this, w1, (byte) 6));
                        return;
                    }
                    return;
                }
                qzc f = b6f.h(i).f();
                ?? tLMethod = new TLMethod();
                tLMethod.bot = w1.u1(this.w0);
                tLMethod.peer = gj7.q1(f);
                String str2 = "";
                tLMethod.offset = (this.e0.isEmpty() || (r4 = this.z0) == null) ? "" : "";
                String str3 = this.S;
                if (str3 != null) {
                    str2 = str3;
                }
                this.t0 = str2;
                tLMethod.query = str2;
                this.s0 = connectionsManager.sendRequestTyped(tLMethod, new lc((byte) 0), new y22(this, w1, i, (byte) 0));
                h0();
            }
        } else if (this.B0) {
            this.B0 = false;
            h0();
        }
    }

    @Override
    public int getCurrentItemTop() {
        int i;
        xa xaVar = this.P;
        if (xaVar.getChildCount() > 0) {
            boolean z = false;
            int i2 = Integer.MAX_VALUE;
            for (int i3 = 0; i3 < xaVar.getChildCount(); i3++) {
                View childAt = xaVar.getChildAt(i3);
                int U = RecyclerView.U(childAt);
                if (U == 0) {
                    z = true;
                }
                if (U >= 0 && childAt.getTop() < i2) {
                    i2 = childAt.getTop();
                }
            }
            if (i2 != Integer.MAX_VALUE) {
                int M = (((i2 - nm.M(56.0f)) - ((int) this.R.c(0.0f))) - this.d.W.c) - nm.M(8.0f);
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
                return nm.M(12.0f) + M;
            }
        }
        return Integer.MAX_VALUE;
    }

    @Override
    public int getFirstOffset() {
        return nm.M(4.0f) + getListTopPadding();
    }

    @Override
    public int getListTopPadding() {
        return (this.P.getPaddingTop() - nm.M(56.0f)) - ((int) this.R.c(0.0f));
    }

    public ArrayList<xa7> getSelected() {
        ArrayList<xa7> arrayList = new ArrayList<>();
        Iterator it = this.a0.iterator();
        while (it.hasNext()) {
            arrayList.add(((mu6) it.next()).e);
        }
        return arrayList;
    }

    @Override
    public int getSelectedItemsCount() {
        return this.a0.size();
    }

    @Override
    public ArrayList<eke> getThemeDescriptions() {
        ArrayList<eke> arrayList = new ArrayList<>();
        int i = aje.u5;
        xa xaVar = this.P;
        arrayList.add(new eke(xaVar, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i));
        arrayList.add(new eke(xaVar, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.c6));
        arrayList.add(new eke(xaVar, 0, new Class[]{View.class}, aje.h0, (Drawable[]) null, (dke) null, aje.X6));
        arrayList.add(new eke(xaVar, 8192, new Class[]{dna.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, aje.c7));
        arrayList.add(new eke(xaVar, 16384, new Class[]{dna.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, aje.e7));
        arrayList.add(new eke(xaVar, 4, new Class[]{dna.class}, aje.Z2, (Drawable[]) null, (dke) null, aje.A6));
        arrayList.add(new eke(xaVar, 4, new Class[]{dna.class}, aje.a3, (Drawable[]) null, (dke) null, aje.t6));
        return arrayList;
    }

    public final void h0() {
        w22 w22Var = this.k0;
        nm.r(w22Var);
        nm.h3(w22Var);
    }

    @Override
    public final boolean s() {
        if (this.O.h()) {
            return true;
        }
        return false;
    }

    public void setDelegate(c32 c32Var) {
        this.f0 = c32Var;
    }

    public void setMaxSelectedFiles(int i) {
        this.T = i;
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    public void setupBlurredSearchField(kn0 kn0Var) {
        wie wieVar = this.c;
        n22 n22Var = this.O;
        if (n22Var != null) {
            n22Var.setupBlurredBackground(kn0Var.c(n22Var, ksg.o(wieVar), false));
        }
        cn3 cn3Var = this.R;
        if (cn3Var != null) {
            in0 c = kn0Var.c(cn3Var, ksg.o(wieVar), false);
            c.s(nm.M(24.0f));
            c.r(nm.M(7.0f));
            cn3Var.setBlurredBackground(c);
        }
    }

    @Override
    public final void w() {
        C();
        v22 v22Var = this.d;
        yv7.f(v22Var.Q2).n(this, yv7.h2);
        int i = v22Var.Q2;
        yv7.f(i).n(this, yv7.j2);
        yv7.f(i).n(this, yv7.i2);
        yv7.f(i).n(this, yv7.a4);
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
    public final void a0(float f, int i) {
    }
}
