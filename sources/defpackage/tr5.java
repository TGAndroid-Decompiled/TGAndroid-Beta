package defpackage;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.PorterDuff;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.os.Build;
import android.util.Pair;
import androidx.core.content.FileProvider;
import j$.util.Objects;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;
public final class tr5 implements as7 {
    public t87 E;
    public String F;
    public boolean G;
    public boolean I;
    public final boolean J;
    public TLRPC.User M;
    public TLRPC.InputFile N;
    public TLRPC.InputFile O;
    public TLRPC.VideoSize P;
    public double Q;
    public final boolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public byte V;
    public final byte W;
    public float X;
    public e a;
    public sr5 b;
    public w22 c;
    public String f;
    public TLRPC.PhotoSize h;
    public TLRPC.PhotoSize n;
    public Bitmap r;
    public boolean s;
    public String w;
    public String x;
    public String y;
    public final int d = ygc.t0;
    public boolean H = true;
    public boolean K = true;
    public boolean L = true;
    public final ImageReceiver e = new ImageReceiver(null);

    public tr5(int i, boolean z, boolean z2) {
        this.R = z;
        this.J = z2;
        this.W = i;
    }

    public final void a() {
        this.U = true;
        String str = this.w;
        int i = this.d;
        if (str != null) {
            qe4.H(i).b(this.w, false);
        }
        if (this.x != null) {
            qe4.H(i).b(this.x, false);
        }
        sr5 sr5Var = this.b;
        if (sr5Var != null) {
            sr5Var.U();
        }
    }

    public final void b() {
        this.w = null;
        this.x = null;
        this.y = null;
        this.E = null;
        if (this.G) {
            this.e.g0(null);
            this.a = null;
            this.b = null;
        }
    }

    public final void c() {
        this.U = false;
        if (this.w == null && this.x == null && this.E == null) {
            this.a = null;
            this.b = null;
        } else {
            this.G = true;
        }
        w22 w22Var = this.c;
        if (w22Var != null) {
            w22Var.d();
            this.c.C0();
        }
    }

    public final void d() {
        byte b;
        vg0 vg0Var;
        boolean z;
        e eVar = this.a;
        if (eVar != null && eVar.getParentActivity() != null) {
            w22 w22Var = this.c;
            if (w22Var == null) {
                w22 w22Var2 = new w22(this.a.getParentActivity(), this.a, this.S, this.T);
                this.c = w22Var2;
                if (this.R) {
                    b = 2;
                } else {
                    b = 1;
                }
                sr5 sr5Var = this.b;
                if (sr5Var != null && sr5Var.x()) {
                    sr5 sr5Var2 = this.b;
                    Objects.requireNonNull(sr5Var2);
                    vg0Var = new vg0(sr5Var2, (byte) 3);
                } else {
                    vg0Var = null;
                }
                w22Var2.Z1 = b;
                w22Var2.a2 = vg0Var;
                w22Var2.b2 = false;
                k22 k22Var = w22Var2.H1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = w22Var2.p1;
                if (k22Var == null || k22Var == chatAttachAlertPhotoLayout) {
                    w22Var2.B2.setVisibility(8);
                }
                byte b2 = w22Var2.Z1;
                cy0 cy0Var = w22Var2.v2;
                if (b2 == 2) {
                    cy0Var.setText(pf6.M0(2131752078, null));
                } else {
                    cy0Var.setText(pf6.M0(2131752080, null));
                }
                if (chatAttachAlertPhotoLayout != null) {
                    w22 w22Var3 = chatAttachAlertPhotoLayout.d;
                    if (w22Var3.Z1 != 0 && !w22Var3.G0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    chatAttachAlertPhotoLayout.v1 = z;
                }
                w22Var = this.c;
                w22Var.d3 = new pr5(this);
                w22Var.V0 = this;
            }
            cy0 cy0Var2 = w22Var.v2;
            byte b3 = this.V;
            if (b3 == 1) {
                cy0Var2.setText(pf6.a0("SetPhotoFor", null, 2131745233, this.M.first_name));
            } else if (b3 == 2) {
                cy0Var2.setText(pf6.a0("SuggestPhotoFor", null, 2131744045, this.M.first_name));
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        sr5 sr5Var;
        e eVar;
        String str;
        int i3 = es7.W1;
        int i4 = es7.V1;
        int i5 = this.d;
        int i6 = es7.U1;
        if (i != i6 && i != i4) {
            if (i == i3) {
                String str2 = (String) objArr[0];
                if (this.E != null) {
                    str = this.x;
                } else {
                    str = this.w;
                }
                if (this.b != null && str2.equals(str)) {
                    float min = Math.min(1.0f, ((float) ((Long) objArr[1]).longValue()) / ((float) ((Long) objArr[2]).longValue()));
                    sr5 sr5Var2 = this.b;
                    this.X = min;
                    sr5Var2.J(min);
                    return;
                }
                return;
            }
            int i7 = es7.S1;
            int i8 = es7.R1;
            int i9 = es7.Z1;
            int i10 = es7.Y1;
            if (i != i10 && i != i9 && i != i8 && i != i7) {
                int i11 = es7.c2;
                int i12 = es7.b2;
                int i13 = es7.a2;
                if (i == i11) {
                    if (((t87) objArr[0]) == this.E && this.a != null) {
                        es7.f(i5).n(this, i13);
                        es7.f(i5).n(this, i11);
                        es7.f(i5).n(this, i12);
                        b();
                        return;
                    }
                    return;
                } else if (i == i12) {
                    if (((t87) objArr[0]) == this.E && this.a != null) {
                        String str3 = (String) objArr[1];
                        long longValue = ((Long) objArr[2]).longValue();
                        long longValue2 = ((Long) objArr[3]).longValue();
                        this.a.getFileLoader().o(str3, false, longValue, longValue2, null);
                        if (longValue2 != 0) {
                            double longValue3 = ((Long) objArr[5]).longValue() / 1000000.0d;
                            double d = this.Q;
                            if (d > longValue3) {
                                this.Q = longValue3;
                            } else {
                                longValue3 = d;
                            }
                            Bitmap r = dda.r(str3, (long) (longValue3 * 1000.0d), null, true);
                            if (r != null) {
                                qe4.H(i5);
                                File L = qe4.L(this.n, null, true, true);
                                if (L != null) {
                                    if (d21.a) {
                                        ve4.d("delete file " + L);
                                    }
                                    L.delete();
                                }
                                qe4.H(i5);
                                File L2 = qe4.L(this.h, null, true, true);
                                if (L2 != null) {
                                    if (d21.a) {
                                        ve4.d("delete file " + L2);
                                    }
                                    L2.delete();
                                }
                                this.h = cr5.U(r, 800.0f, 800.0f, 80, 320, 320);
                                TLRPC.PhotoSize U = cr5.U(r, 150.0f, 150.0f, 80, 150, 150);
                                this.n = U;
                                if (U != null) {
                                    try {
                                        qe4.H(i5);
                                        Bitmap decodeFile = BitmapFactory.decodeFile(qe4.L(this.n, null, true, true).getAbsolutePath());
                                        cr5.z().L(new BitmapDrawable(decodeFile), this.n.location.volume_id + "_" + this.n.location.local_id + "@50_50", true);
                                    } catch (Throwable unused) {
                                    }
                                }
                            }
                            es7.f(i5).n(this, i13);
                            es7.f(i5).n(this, i11);
                            es7.f(i5).n(this, i12);
                            this.y = str3;
                            this.x = str3;
                            this.E = null;
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == i13 && ((t87) objArr[0]) == this.E && (eVar = this.a) != null) {
                    this.x = (String) objArr[1];
                    eVar.getFileLoader().i0(this.x, false, false, (int) this.E.r0.q, 33554432, false);
                    return;
                } else {
                    return;
                }
            }
            this.X = 1.0f;
            if (((String) objArr[0]).equals(this.w)) {
                es7.f(i5).n(this, i10);
                es7.f(i5).n(this, i9);
                es7.f(i5).n(this, i8);
                es7.f(i5).n(this, i7);
                this.w = null;
                if (i != i10 && i != i8) {
                    this.e.g0(null);
                    sr5 sr5Var3 = this.b;
                    if (sr5Var3 != null) {
                        sr5Var3.U();
                        return;
                    }
                    return;
                }
                r(false, cr5.H(this.F, null, 800.0f, 800.0f, true), null);
                return;
            }
            return;
        }
        String str4 = (String) objArr[0];
        if (str4.equals(this.w)) {
            this.w = null;
            if (i == i6) {
                this.N = (TLRPC.InputFile) objArr[1];
            }
        } else if (str4.equals(this.x)) {
            this.x = null;
            if (i == i6) {
                this.O = (TLRPC.InputFile) objArr[1];
            }
        } else {
            return;
        }
        if (this.w == null && this.x == null && this.E == null) {
            es7.f(i5).n(this, i6);
            es7.f(i5).n(this, i3);
            es7.f(i5).n(this, i4);
            if (i == i6 && (sr5Var = this.b) != null) {
                sr5Var.V(this.N, this.O, this.Q, this.y, this.h, this.n, this.s, this.P);
            }
            b();
        }
    }

    public final void e(ArrayList arrayList, boolean z) {
        t87 t87Var;
        boolean z2;
        Bitmap H;
        if (!arrayList.isEmpty()) {
            cda cdaVar = (cda) arrayList.get(0);
            Bitmap bitmap = null;
            if ((cdaVar.o || cdaVar.k != null) && !cdaVar.p) {
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.id = 0;
                tL_message.message = "";
                tL_message.media = new TLRPC.TL_messageMediaEmpty();
                tL_message.action = new TLRPC.TL_messageActionEmpty();
                tL_message.dialog_id = 0L;
                t87Var = new t87(ygc.t0, tL_message, false, false);
                t87Var.k.attachPath = new File(qe4.A(4), mka.p() + "_avatar.mp4").getAbsolutePath();
                t87Var.r0 = cdaVar.k;
                t87Var.s = cdaVar.v;
                bitmap = cr5.H(cdaVar.e, null, 800.0f, 800.0f, true);
            } else {
                String str = cdaVar.c;
                if (str != null) {
                    H = cr5.H(str, null, 800.0f, 800.0f, true);
                } else {
                    ps6 ps6Var = cdaVar.l;
                    if (ps6Var != null) {
                        TLRPC.Photo photo = ps6Var.K;
                        ImageReceiver imageReceiver = this.e;
                        int i = this.d;
                        if (photo != null) {
                            TLRPC.PhotoSize x = qe4.x(photo.sizes, ol.Z0(false), false, null, false);
                            if (x != null) {
                                qe4.H(i);
                                File L = qe4.L(x, null, true, true);
                                this.F = L.getAbsolutePath();
                                if (!L.exists()) {
                                    qe4.H(i);
                                    L = qe4.L(x, null, false, true);
                                    if (!L.exists()) {
                                        L = null;
                                    }
                                }
                                if (L != null) {
                                    H = cr5.H(L.getAbsolutePath(), null, 800.0f, 800.0f, true);
                                } else {
                                    es7.f(i).a(this, es7.Y1);
                                    es7.f(i).a(this, es7.Z1);
                                    this.w = qe4.s(null, x.location);
                                    imageReceiver.d0(dr5.i(x, cdaVar.l.K), null, null, "jpg", null, 1);
                                }
                            }
                            H = null;
                        } else if (ps6Var.C != null) {
                            File file = new File(qe4.A(4), Utilities.a(cdaVar.l.C) + "." + cr5.x(cdaVar.l.C, "jpg"));
                            this.F = file.getAbsolutePath();
                            if (file.exists() && file.length() != 0) {
                                H = cr5.H(file.getAbsolutePath(), null, 800.0f, 800.0f, true);
                            } else {
                                this.w = cdaVar.l.C;
                                es7.f(i).a(this, es7.R1);
                                es7.f(i).a(this, es7.S1);
                                imageReceiver.e0(cdaVar.l.C, null, null, "jpg", 1L);
                            }
                        }
                    }
                    z2 = z;
                    t87Var = null;
                    r(z2, bitmap, t87Var);
                }
                t87Var = null;
                bitmap = H;
            }
            z2 = z;
            r(z2, bitmap, t87Var);
        }
    }

    public final boolean f(Dialog dialog) {
        w22 w22Var = this.c;
        if (w22Var == null || dialog != w22Var) {
            return false;
        }
        w22Var.p1.p0(false);
        this.c.d();
        this.c.p1.v0(true);
        return true;
    }

    public final boolean g() {
        if (this.w == null && this.x == null && this.E == null) {
            return false;
        }
        return true;
    }

    public final void h(int i, int i2, Intent intent) {
        if (i2 == -1) {
            if (i != 0 && i != 2) {
                if (i == 13) {
                    this.a.getParentActivity().overridePendingTransition(2130771980, 2130771981);
                    PhotoViewer.r0().T1(null, this.a, null);
                    o(this.f, null, ol.O0(this.f), false);
                    ol.e(this.f);
                    this.f = null;
                    return;
                } else if (i == 14) {
                    if (intent != null && intent.getData() != null) {
                        ol.d3(new ok5(this, intent.getData(), (byte) 9));
                        return;
                    }
                    return;
                } else if (i == 15) {
                    p(this.f, null, true);
                    ol.e(this.f);
                    this.f = null;
                    return;
                } else {
                    return;
                }
            }
            d();
            w22 w22Var = this.c;
            if (w22Var != null) {
                w22Var.p1.z0(i, intent, this.f);
            }
            this.f = null;
        }
    }

    public final void i() {
        w22 w22Var = this.c;
        if (w22Var != null) {
            w22Var.F0();
        }
    }

    public final void j(int i, String[] strArr, int[] iArr) {
        w22 w22Var = this.c;
        if (w22Var != null) {
            if (i == 17) {
                w22Var.p1.j0(false);
                this.c.p1.n0();
            } else if (i == 4) {
                w22Var.p1.n0();
            }
        }
    }

    public final void k() {
        w22 w22Var = this.c;
        if (w22Var != null) {
            w22Var.G0();
        }
    }

    public final void l() {
        e eVar = this.a;
        if (eVar != null && eVar.getParentActivity() != null) {
            try {
                if (this.a.getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                    this.a.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 20);
                    return;
                }
                Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
                File r0 = ol.r0(null, false);
                if (r0 != null) {
                    if (Build.VERSION.SDK_INT >= 24) {
                        Activity parentActivity = this.a.getParentActivity();
                        a.d();
                        intent.putExtra("output", FileProvider.c(parentActivity, "org.telegram.messenger.beta.provider", r0));
                        intent.addFlags(2);
                        intent.addFlags(1);
                    } else {
                        intent.putExtra("output", Uri.fromFile(r0));
                    }
                    this.f = r0.getAbsolutePath();
                }
                this.a.startActivityForResult(intent, 13);
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
    }

    public final void m() {
        int i;
        e eVar = this.a;
        if (eVar == null) {
            return;
        }
        Activity parentActivity = eVar.getParentActivity();
        if (Build.VERSION.SDK_INT >= 33 && parentActivity != null) {
            if (parentActivity.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") != 0 || parentActivity.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") != 0) {
                parentActivity.requestPermissions(new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"}, 151);
                return;
            }
        } else if (parentActivity != null && parentActivity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
            parentActivity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 151);
            return;
        }
        if (this.R) {
            i = 3;
        } else {
            i = 1;
        }
        wc8 wc8Var = new wc8(i, false, false, null);
        wc8Var.F = this.K;
        wc8Var.Y = new nz3(this, (byte) 12);
        this.a.presentFragment(wc8Var);
    }

    public final void n(boolean z, Runnable runnable, DialogInterface.OnDismissListener onDismissListener, int i) {
        ey0 ey0Var;
        e eVar = this.a;
        if (eVar != null && eVar.getParentActivity() != null) {
            this.U = false;
            this.V = i;
            boolean z2 = this.H;
            e eVar2 = this.a;
            if (z2) {
                if (eVar2 != null && eVar2.getParentActivity() != null) {
                    d();
                    w22 w22Var = this.c;
                    w22Var.Y2 = this.I;
                    w22Var.X0(1, false);
                    this.c.p1.getClass();
                    ChatAttachAlertPhotoLayout.x0();
                    this.c.v0();
                    w22 w22Var2 = this.c;
                    w22Var2.R = onDismissListener;
                    byte b = this.V;
                    if (b != 0) {
                        w22Var2.R0 = new rr5(b, this.M);
                    }
                    this.a.showDialog(w22Var2);
                    return;
                }
                return;
            }
            ky0 i2 = op8.i(eVar2.getParentActivity(), false, 1, null);
            if (i == 1) {
                i2.O = pf6.a0("SetPhotoFor", null, 2131745233, this.M.first_name);
                i2.P = true;
            } else if (i == 2) {
                i2.O = pf6.a0("SuggestPhotoFor", null, 2131744045, this.M.first_name);
                i2.P = true;
            } else {
                i2.O = pf6.M0(2131752080, null);
                i2.P = true;
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            z00.s(null, 2131752070, arrayList, 2131232094, arrayList2);
            arrayList3.add(0);
            if (this.R) {
                z00.s(null, 2131752077, arrayList, 2131232426, arrayList2);
                arrayList3.add(4);
            }
            z00.s(null, 2131752085, arrayList, 2131232300, arrayList2);
            arrayList3.add(1);
            if (this.K) {
                z00.s(null, 2131752083, arrayList, 2131232362, arrayList2);
                arrayList3.add(2);
            }
            if (z) {
                z00.s(null, 2131751471, arrayList, 2131232116, arrayList2);
                arrayList3.add(3);
            }
            int[] iArr = new int[arrayList2.size()];
            int size = arrayList2.size();
            for (int i3 = 0; i3 < size; i3++) {
                iArr[i3] = ((Integer) arrayList2.get(i3)).intValue();
            }
            or5 or5Var = new or5(this, arrayList3, runnable, (byte) 0);
            i2.L = (CharSequence[]) arrayList.toArray(new CharSequence[0]);
            i2.M = iArr;
            i2.K = or5Var;
            i2.G0 = onDismissListener;
            this.a.showDialog(i2);
            if (z) {
                int i4 = xtb.q7;
                int w0 = xtb.w0(null, i4, false);
                int i5 = xtb.p7;
                i2.s0(arrayList.size() - 1, w0, xtb.w0(null, i5, false));
                int size2 = arrayList.size() - 1;
                if (size2 >= 0 && size2 < i2.v0.size() && (ey0Var = (ey0) i2.v0.get(size2)) != null && ey0Var.getTextView() != null && ey0Var.getImageView() != null) {
                    vub.X(ey0Var.getTextView(), i4, null);
                    vub.s(ey0Var.getImageView(), i5, null, PorterDuff.Mode.MULTIPLY);
                }
            }
        }
    }

    public final void o(String str, String str2, Pair pair, boolean z) {
        ArrayList arrayList = new ArrayList();
        ls6 ls6Var = new ls6(0, str, ((Integer) pair.first).intValue(), false, 0, 0);
        ls6Var.m(pair);
        ls6Var.b = z;
        ls6Var.c = str2;
        arrayList.add(ls6Var);
        PhotoViewer.r0().T1(null, this.a, null);
        PhotoViewer.r0().o1(arrayList, 0, 1, false, new qr5(this, arrayList), null);
        PhotoViewer.r0().Q = true;
    }

    public final void p(String str, String str2, boolean z) {
        o(str, str2, new Pair(0, 0), z);
    }

    public final void q() {
        if (this.a == null) {
            return;
        }
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        ke8 ke8Var = new ke8(0, null, hashMap, arrayList, 1, false, null, this.S);
        ?? obj = new Object();
        obj.d = this;
        obj.b = hashMap;
        obj.c = arrayList;
        ke8Var.t0 = obj;
        ke8Var.k0(1, false);
        ke8Var.q0 = this.b.getInitialSearchString();
        boolean z = this.T;
        e eVar = this.a;
        if (z) {
            eVar.showAsSheet(ke8Var);
        } else {
            eVar.presentFragment(ke8Var);
        }
    }

    public final void r(boolean z, Bitmap bitmap, t87 t87Var) {
        TLRPC.VideoSize videoSize;
        if (bitmap != null) {
            this.O = null;
            this.N = null;
            this.E = null;
            this.y = null;
            if (t87Var == null) {
                videoSize = null;
            } else {
                videoSize = t87Var.s;
            }
            this.P = videoSize;
            this.h = cr5.U(bitmap, 800.0f, 800.0f, 80, 320, 320);
            TLRPC.PhotoSize U = cr5.U(bitmap, 150.0f, 150.0f, 80, 150, 150);
            this.n = U;
            if (U != null) {
                try {
                    qe4.H(this.d);
                    Bitmap decodeFile = BitmapFactory.decodeFile(qe4.L(this.n, null, true, true).getAbsolutePath());
                    this.r = decodeFile;
                    cr5.z().L(new BitmapDrawable(decodeFile), this.n.location.volume_id + "_" + this.n.location.local_id + "@50_50", true);
                } catch (Throwable unused) {
                }
            }
            bitmap.recycle();
            if (this.h != null) {
                ygc.h(this.d).u(false);
                StringBuilder sb = new StringBuilder();
                sb.append(qe4.A(4));
                sb.append("/");
                sb.append(this.h.location.volume_id);
                sb.append("_");
                this.w = dn9.l(sb, this.h.location.local_id, ".jpg");
                if (this.L) {
                    if (t87Var != null && t87Var.r0 != null) {
                        if (this.J && !zg7.s1(this.d).l4.M0.f) {
                            sr5 sr5Var = this.b;
                            if (sr5Var != null) {
                                sr5Var.P(z, true);
                            }
                            sr5 sr5Var2 = this.b;
                            if (sr5Var2 != null) {
                                sr5Var2.V(null, null, 0.0d, null, this.h, this.n, this.s, null);
                                this.b.V(null, null, this.Q, this.y, this.h, this.n, this.s, this.P);
                                b();
                                return;
                            }
                            return;
                        }
                        this.E = t87Var;
                        pkc pkcVar = t87Var.r0;
                        long j = pkcVar.a;
                        if (j < 0) {
                            j = 0;
                        }
                        this.Q = (pkcVar.c - j) / 1000000.0d;
                        pkcVar.Y = false;
                        es7.f(this.d).a(this, es7.a2);
                        es7.f(this.d).a(this, es7.c2);
                        es7.f(this.d).a(this, es7.b2);
                        MediaController.y().i0(t87Var, true, true, false);
                        this.w = null;
                        sr5 sr5Var3 = this.b;
                        if (sr5Var3 != null) {
                            sr5Var3.P(z, true);
                        }
                        this.s = true;
                    } else {
                        sr5 sr5Var4 = this.b;
                        if (sr5Var4 != null) {
                            sr5Var4.P(z, false);
                        }
                        this.s = false;
                    }
                    es7.f(this.d).a(this, es7.U1);
                    es7.f(this.d).a(this, es7.W1);
                    es7.f(this.d).a(this, es7.V1);
                    if (this.w != null) {
                        qe4.H(this.d).j0(false, 16777216, this.w, true);
                    }
                }
                sr5 sr5Var5 = this.b;
                if (sr5Var5 != null) {
                    sr5Var5.V(null, null, 0.0d, null, this.h, this.n, this.s, null);
                }
            }
        }
    }

    public final void s(ls6 ls6Var) {
        Bitmap H;
        String str = ls6Var.h;
        if (str == null) {
            str = ls6Var.I;
        }
        t87 t87Var = null;
        if ((ls6Var.b || ls6Var.s != null) && !ls6Var.d()) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.id = 0;
            tL_message.message = "";
            tL_message.media = new TLRPC.TL_messageMediaEmpty();
            tL_message.action = new TLRPC.TL_messageActionEmpty();
            tL_message.dialog_id = 0L;
            t87 t87Var2 = new t87(ygc.t0, tL_message, false, false);
            TLRPC.Message message = t87Var2.k;
            File A = qe4.A(4);
            message.attachPath = new File(A, mka.p() + "_avatar.mp4").getAbsolutePath();
            t87Var2.r0 = ls6Var.s;
            t87Var2.s = ls6Var.S;
            H = cr5.H(ls6Var.c, null, 800.0f, 800.0f, true);
            t87Var = t87Var2;
        } else {
            H = cr5.H(str, null, 800.0f, 800.0f, true);
        }
        r(false, H, t87Var);
    }
}
