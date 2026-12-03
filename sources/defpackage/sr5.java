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
public final class sr5 implements zr7 {
    public s87 E;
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
    public rr5 b;
    public w22 c;
    public String f;
    public TLRPC.PhotoSize h;
    public TLRPC.PhotoSize n;
    public Bitmap r;
    public boolean s;
    public String w;
    public String x;
    public String y;
    public final int d = xgc.t0;
    public boolean H = true;
    public boolean K = true;
    public boolean L = true;
    public final ImageReceiver e = new ImageReceiver(null);

    public sr5(int i, boolean z, boolean z2) {
        this.R = z;
        this.J = z2;
        this.W = i;
    }

    public final void a() {
        this.U = true;
        String str = this.w;
        int i = this.d;
        if (str != null) {
            pe4.H(i).b(this.w, false);
        }
        if (this.x != null) {
            pe4.H(i).b(this.x, false);
        }
        rr5 rr5Var = this.b;
        if (rr5Var != null) {
            rr5Var.U();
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
                rr5 rr5Var = this.b;
                if (rr5Var != null && rr5Var.x()) {
                    rr5 rr5Var2 = this.b;
                    Objects.requireNonNull(rr5Var2);
                    vg0Var = new vg0(rr5Var2, (byte) 3);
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
                    cy0Var.setText(of6.M0(2131752078, null));
                } else {
                    cy0Var.setText(of6.M0(2131752080, null));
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
                w22Var.d3 = new or5(this);
                w22Var.V0 = this;
            }
            cy0 cy0Var2 = w22Var.v2;
            byte b3 = this.V;
            if (b3 == 1) {
                cy0Var2.setText(of6.a0("SetPhotoFor", null, 2131745233, this.M.first_name));
            } else if (b3 == 2) {
                cy0Var2.setText(of6.a0("SuggestPhotoFor", null, 2131744045, this.M.first_name));
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        rr5 rr5Var;
        e eVar;
        String str;
        int i3 = ds7.W1;
        int i4 = ds7.V1;
        int i5 = this.d;
        int i6 = ds7.U1;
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
                    rr5 rr5Var2 = this.b;
                    this.X = min;
                    rr5Var2.J(min);
                    return;
                }
                return;
            }
            int i7 = ds7.S1;
            int i8 = ds7.R1;
            int i9 = ds7.Z1;
            int i10 = ds7.Y1;
            if (i != i10 && i != i9 && i != i8 && i != i7) {
                int i11 = ds7.c2;
                int i12 = ds7.b2;
                int i13 = ds7.a2;
                if (i == i11) {
                    if (((s87) objArr[0]) == this.E && this.a != null) {
                        ds7.f(i5).n(this, i13);
                        ds7.f(i5).n(this, i11);
                        ds7.f(i5).n(this, i12);
                        b();
                        return;
                    }
                    return;
                } else if (i == i12) {
                    if (((s87) objArr[0]) == this.E && this.a != null) {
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
                            Bitmap r = cda.r(str3, (long) (longValue3 * 1000.0d), null, true);
                            if (r != null) {
                                pe4.H(i5);
                                File L = pe4.L(this.n, null, true, true);
                                if (L != null) {
                                    if (d21.a) {
                                        ue4.d("delete file " + L);
                                    }
                                    L.delete();
                                }
                                pe4.H(i5);
                                File L2 = pe4.L(this.h, null, true, true);
                                if (L2 != null) {
                                    if (d21.a) {
                                        ue4.d("delete file " + L2);
                                    }
                                    L2.delete();
                                }
                                this.h = br5.U(r, 800.0f, 800.0f, 80, 320, 320);
                                TLRPC.PhotoSize U = br5.U(r, 150.0f, 150.0f, 80, 150, 150);
                                this.n = U;
                                if (U != null) {
                                    try {
                                        pe4.H(i5);
                                        Bitmap decodeFile = BitmapFactory.decodeFile(pe4.L(this.n, null, true, true).getAbsolutePath());
                                        br5.z().L(new BitmapDrawable(decodeFile), this.n.location.volume_id + "_" + this.n.location.local_id + "@50_50", true);
                                    } catch (Throwable unused) {
                                    }
                                }
                            }
                            ds7.f(i5).n(this, i13);
                            ds7.f(i5).n(this, i11);
                            ds7.f(i5).n(this, i12);
                            this.y = str3;
                            this.x = str3;
                            this.E = null;
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == i13 && ((s87) objArr[0]) == this.E && (eVar = this.a) != null) {
                    this.x = (String) objArr[1];
                    eVar.getFileLoader().i0(this.x, false, false, (int) this.E.r0.q, 33554432, false);
                    return;
                } else {
                    return;
                }
            }
            this.X = 1.0f;
            if (((String) objArr[0]).equals(this.w)) {
                ds7.f(i5).n(this, i10);
                ds7.f(i5).n(this, i9);
                ds7.f(i5).n(this, i8);
                ds7.f(i5).n(this, i7);
                this.w = null;
                if (i != i10 && i != i8) {
                    this.e.g0(null);
                    rr5 rr5Var3 = this.b;
                    if (rr5Var3 != null) {
                        rr5Var3.U();
                        return;
                    }
                    return;
                }
                r(false, br5.H(this.F, null, 800.0f, 800.0f, true), null);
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
            ds7.f(i5).n(this, i6);
            ds7.f(i5).n(this, i3);
            ds7.f(i5).n(this, i4);
            if (i == i6 && (rr5Var = this.b) != null) {
                rr5Var.V(this.N, this.O, this.Q, this.y, this.h, this.n, this.s, this.P);
            }
            b();
        }
    }

    public final void e(ArrayList arrayList, boolean z) {
        s87 s87Var;
        boolean z2;
        Bitmap H;
        if (!arrayList.isEmpty()) {
            bda bdaVar = (bda) arrayList.get(0);
            Bitmap bitmap = null;
            if ((bdaVar.o || bdaVar.k != null) && !bdaVar.p) {
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.id = 0;
                tL_message.message = "";
                tL_message.media = new TLRPC.TL_messageMediaEmpty();
                tL_message.action = new TLRPC.TL_messageActionEmpty();
                tL_message.dialog_id = 0L;
                s87Var = new s87(xgc.t0, tL_message, false, false);
                s87Var.k.attachPath = new File(pe4.A(4), lka.p() + "_avatar.mp4").getAbsolutePath();
                s87Var.r0 = bdaVar.k;
                s87Var.s = bdaVar.v;
                bitmap = br5.H(bdaVar.e, null, 800.0f, 800.0f, true);
            } else {
                String str = bdaVar.c;
                if (str != null) {
                    H = br5.H(str, null, 800.0f, 800.0f, true);
                } else {
                    os6 os6Var = bdaVar.l;
                    if (os6Var != null) {
                        TLRPC.Photo photo = os6Var.K;
                        ImageReceiver imageReceiver = this.e;
                        int i = this.d;
                        if (photo != null) {
                            TLRPC.PhotoSize x = pe4.x(photo.sizes, ol.Z0(false), false, null, false);
                            if (x != null) {
                                pe4.H(i);
                                File L = pe4.L(x, null, true, true);
                                this.F = L.getAbsolutePath();
                                if (!L.exists()) {
                                    pe4.H(i);
                                    L = pe4.L(x, null, false, true);
                                    if (!L.exists()) {
                                        L = null;
                                    }
                                }
                                if (L != null) {
                                    H = br5.H(L.getAbsolutePath(), null, 800.0f, 800.0f, true);
                                } else {
                                    ds7.f(i).a(this, ds7.Y1);
                                    ds7.f(i).a(this, ds7.Z1);
                                    this.w = pe4.s(null, x.location);
                                    imageReceiver.d0(cr5.i(x, bdaVar.l.K), null, null, "jpg", null, 1);
                                }
                            }
                            H = null;
                        } else if (os6Var.C != null) {
                            File file = new File(pe4.A(4), Utilities.a(bdaVar.l.C) + "." + br5.x(bdaVar.l.C, "jpg"));
                            this.F = file.getAbsolutePath();
                            if (file.exists() && file.length() != 0) {
                                H = br5.H(file.getAbsolutePath(), null, 800.0f, 800.0f, true);
                            } else {
                                this.w = bdaVar.l.C;
                                ds7.f(i).a(this, ds7.R1);
                                ds7.f(i).a(this, ds7.S1);
                                imageReceiver.e0(bdaVar.l.C, null, null, "jpg", 1L);
                            }
                        }
                    }
                    z2 = z;
                    s87Var = null;
                    r(z2, bitmap, s87Var);
                }
                s87Var = null;
                bitmap = H;
            }
            z2 = z;
            r(z2, bitmap, s87Var);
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
                        ol.d3(new nk5(this, intent.getData(), (byte) 9));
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
                ue4.g(e, true);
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
        vc8 vc8Var = new vc8(i, false, false, null);
        vc8Var.F = this.K;
        vc8Var.Y = new nz3(this, (byte) 12);
        this.a.presentFragment(vc8Var);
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
                        w22Var2.R0 = new qr5(b, this.M);
                    }
                    this.a.showDialog(w22Var2);
                    return;
                }
                return;
            }
            ky0 i2 = np8.i(eVar2.getParentActivity(), false, 1, null);
            if (i == 1) {
                i2.O = of6.a0("SetPhotoFor", null, 2131745233, this.M.first_name);
                i2.P = true;
            } else if (i == 2) {
                i2.O = of6.a0("SuggestPhotoFor", null, 2131744045, this.M.first_name);
                i2.P = true;
            } else {
                i2.O = of6.M0(2131752080, null);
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
            nr5 nr5Var = new nr5(this, arrayList3, runnable, (byte) 0);
            i2.L = (CharSequence[]) arrayList.toArray(new CharSequence[0]);
            i2.M = iArr;
            i2.K = nr5Var;
            i2.G0 = onDismissListener;
            this.a.showDialog(i2);
            if (z) {
                int i4 = wtb.q7;
                int w0 = wtb.w0(null, i4, false);
                int i5 = wtb.p7;
                i2.s0(arrayList.size() - 1, w0, wtb.w0(null, i5, false));
                int size2 = arrayList.size() - 1;
                if (size2 >= 0 && size2 < i2.v0.size() && (ey0Var = (ey0) i2.v0.get(size2)) != null && ey0Var.getTextView() != null && ey0Var.getImageView() != null) {
                    uub.X(ey0Var.getTextView(), i4, null);
                    uub.s(ey0Var.getImageView(), i5, null, PorterDuff.Mode.MULTIPLY);
                }
            }
        }
    }

    public final void o(String str, String str2, Pair pair, boolean z) {
        ArrayList arrayList = new ArrayList();
        ks6 ks6Var = new ks6(0, str, ((Integer) pair.first).intValue(), false, 0, 0);
        ks6Var.m(pair);
        ks6Var.b = z;
        ks6Var.c = str2;
        arrayList.add(ks6Var);
        PhotoViewer.r0().T1(null, this.a, null);
        PhotoViewer.r0().o1(arrayList, 0, 1, false, new pr5(this, arrayList), null);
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
        je8 je8Var = new je8(0, null, hashMap, arrayList, 1, false, null, this.S);
        ?? obj = new Object();
        obj.d = this;
        obj.b = hashMap;
        obj.c = arrayList;
        je8Var.t0 = obj;
        je8Var.k0(1, false);
        je8Var.q0 = this.b.getInitialSearchString();
        boolean z = this.T;
        e eVar = this.a;
        if (z) {
            eVar.showAsSheet(je8Var);
        } else {
            eVar.presentFragment(je8Var);
        }
    }

    public final void r(boolean z, Bitmap bitmap, s87 s87Var) {
        TLRPC.VideoSize videoSize;
        if (bitmap != null) {
            this.O = null;
            this.N = null;
            this.E = null;
            this.y = null;
            if (s87Var == null) {
                videoSize = null;
            } else {
                videoSize = s87Var.s;
            }
            this.P = videoSize;
            this.h = br5.U(bitmap, 800.0f, 800.0f, 80, 320, 320);
            TLRPC.PhotoSize U = br5.U(bitmap, 150.0f, 150.0f, 80, 150, 150);
            this.n = U;
            if (U != null) {
                try {
                    pe4.H(this.d);
                    Bitmap decodeFile = BitmapFactory.decodeFile(pe4.L(this.n, null, true, true).getAbsolutePath());
                    this.r = decodeFile;
                    br5.z().L(new BitmapDrawable(decodeFile), this.n.location.volume_id + "_" + this.n.location.local_id + "@50_50", true);
                } catch (Throwable unused) {
                }
            }
            bitmap.recycle();
            if (this.h != null) {
                xgc.h(this.d).u(false);
                StringBuilder sb = new StringBuilder();
                sb.append(pe4.A(4));
                sb.append("/");
                sb.append(this.h.location.volume_id);
                sb.append("_");
                this.w = cn9.l(sb, this.h.location.local_id, ".jpg");
                if (this.L) {
                    if (s87Var != null && s87Var.r0 != null) {
                        if (this.J && !yg7.s1(this.d).l4.N0.f) {
                            rr5 rr5Var = this.b;
                            if (rr5Var != null) {
                                rr5Var.P(z, true);
                            }
                            rr5 rr5Var2 = this.b;
                            if (rr5Var2 != null) {
                                rr5Var2.V(null, null, 0.0d, null, this.h, this.n, this.s, null);
                                this.b.V(null, null, this.Q, this.y, this.h, this.n, this.s, this.P);
                                b();
                                return;
                            }
                            return;
                        }
                        this.E = s87Var;
                        okc okcVar = s87Var.r0;
                        long j = okcVar.a;
                        if (j < 0) {
                            j = 0;
                        }
                        this.Q = (okcVar.c - j) / 1000000.0d;
                        okcVar.Y = false;
                        ds7.f(this.d).a(this, ds7.a2);
                        ds7.f(this.d).a(this, ds7.c2);
                        ds7.f(this.d).a(this, ds7.b2);
                        MediaController.y().i0(s87Var, true, true, false);
                        this.w = null;
                        rr5 rr5Var3 = this.b;
                        if (rr5Var3 != null) {
                            rr5Var3.P(z, true);
                        }
                        this.s = true;
                    } else {
                        rr5 rr5Var4 = this.b;
                        if (rr5Var4 != null) {
                            rr5Var4.P(z, false);
                        }
                        this.s = false;
                    }
                    ds7.f(this.d).a(this, ds7.U1);
                    ds7.f(this.d).a(this, ds7.W1);
                    ds7.f(this.d).a(this, ds7.V1);
                    if (this.w != null) {
                        pe4.H(this.d).j0(false, 16777216, this.w, true);
                    }
                }
                rr5 rr5Var5 = this.b;
                if (rr5Var5 != null) {
                    rr5Var5.V(null, null, 0.0d, null, this.h, this.n, this.s, null);
                }
            }
        }
    }

    public final void s(ks6 ks6Var) {
        Bitmap H;
        String str = ks6Var.h;
        if (str == null) {
            str = ks6Var.I;
        }
        s87 s87Var = null;
        if ((ks6Var.b || ks6Var.s != null) && !ks6Var.d()) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.id = 0;
            tL_message.message = "";
            tL_message.media = new TLRPC.TL_messageMediaEmpty();
            tL_message.action = new TLRPC.TL_messageActionEmpty();
            tL_message.dialog_id = 0L;
            s87 s87Var2 = new s87(xgc.t0, tL_message, false, false);
            TLRPC.Message message = s87Var2.k;
            File A = pe4.A(4);
            message.attachPath = new File(A, lka.p() + "_avatar.mp4").getAbsolutePath();
            s87Var2.r0 = ks6Var.s;
            s87Var2.s = ks6Var.S;
            H = br5.H(ks6Var.c, null, 800.0f, 800.0f, true);
            s87Var = s87Var2;
        } else {
            H = br5.H(str, null, 800.0f, 800.0f, true);
        }
        r(false, H, s87Var);
    }
}
