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
import android.widget.TextView;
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
public final class up5 implements kp7 {
    public s67 E;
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
    public tp5 b;
    public o22 c;
    public String f;
    public TLRPC.PhotoSize h;
    public TLRPC.PhotoSize n;
    public Bitmap r;
    public boolean s;
    public String w;
    public String x;
    public String y;
    public final int d = aec.t0;
    public boolean H = true;
    public boolean K = true;
    public boolean L = true;
    public final ImageReceiver e = new ImageReceiver(null);

    public up5(int i, boolean z, boolean z2) {
        this.R = z;
        this.J = z2;
        this.W = i;
    }

    public final void a() {
        this.U = true;
        String str = this.w;
        int i = this.d;
        if (str != null) {
            ad4.G(i).b(this.w, false);
        }
        if (this.x != null) {
            ad4.G(i).b(this.x, false);
        }
        tp5 tp5Var = this.b;
        if (tp5Var != null) {
            tp5Var.T();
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
        o22 o22Var = this.c;
        if (o22Var != null) {
            o22Var.H();
            this.c.f1();
        }
    }

    public final void d() {
        byte b;
        yg0 yg0Var;
        boolean z;
        e eVar = this.a;
        if (eVar != null && eVar.getParentActivity() != null) {
            o22 o22Var = this.c;
            if (o22Var == null) {
                o22 o22Var2 = new o22(this.a.getParentActivity(), this.a, this.S, this.T);
                this.c = o22Var2;
                if (this.R) {
                    b = 2;
                } else {
                    b = 1;
                }
                tp5 tp5Var = this.b;
                if (tp5Var != null && tp5Var.w()) {
                    tp5 tp5Var2 = this.b;
                    Objects.requireNonNull(tp5Var2);
                    yg0Var = new yg0(tp5Var2, (byte) 2);
                } else {
                    yg0Var = null;
                }
                o22Var2.N2 = b;
                o22Var2.O2 = yg0Var;
                o22Var2.P2 = false;
                g22 g22Var = o22Var2.v2;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = o22Var2.d2;
                if (g22Var == null || g22Var == chatAttachAlertPhotoLayout) {
                    o22Var2.u3.setVisibility(8);
                }
                byte b2 = o22Var2.N2;
                TextView textView = o22Var2.g3;
                if (b2 == 2) {
                    textView.setText(nd6.M0(2131752054, null));
                } else {
                    textView.setText(nd6.M0(2131752056, null));
                }
                if (chatAttachAlertPhotoLayout != null) {
                    o22 o22Var3 = chatAttachAlertPhotoLayout.b;
                    if (o22Var3.N2 != 0 && !o22Var3.z1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    chatAttachAlertPhotoLayout.l1 = z;
                }
                o22Var = this.c;
                o22Var.W3 = new qp5(this);
                o22Var.O1 = this;
            }
            TextView textView2 = o22Var.g3;
            byte b3 = this.V;
            if (b3 == 1) {
                textView2.setText(nd6.a0("SetPhotoFor", null, 2131745214, this.M.first_name));
            } else if (b3 == 2) {
                textView2.setText(nd6.a0("SuggestPhotoFor", null, 2131744027, this.M.first_name));
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        tp5 tp5Var;
        e eVar;
        String str;
        int i3 = op7.W1;
        int i4 = op7.V1;
        int i5 = this.d;
        int i6 = op7.U1;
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
                    tp5 tp5Var2 = this.b;
                    this.X = min;
                    tp5Var2.H(min);
                    return;
                }
                return;
            }
            int i7 = op7.S1;
            int i8 = op7.R1;
            int i9 = op7.Z1;
            int i10 = op7.Y1;
            if (i != i10 && i != i9 && i != i8 && i != i7) {
                int i11 = op7.c2;
                int i12 = op7.b2;
                int i13 = op7.a2;
                if (i == i11) {
                    if (((s67) objArr[0]) == this.E && this.a != null) {
                        op7.f(i5).n(this, i13);
                        op7.f(i5).n(this, i11);
                        op7.f(i5).n(this, i12);
                        b();
                        return;
                    }
                    return;
                } else if (i == i12) {
                    if (((s67) objArr[0]) == this.E && this.a != null) {
                        String str3 = (String) objArr[1];
                        long longValue = ((Long) objArr[2]).longValue();
                        long longValue2 = ((Long) objArr[3]).longValue();
                        this.a.getFileLoader().n(str3, false, longValue, longValue2, null);
                        if (longValue2 != 0) {
                            double longValue3 = ((Long) objArr[5]).longValue() / 1000000.0d;
                            double d = this.Q;
                            if (d > longValue3) {
                                this.Q = longValue3;
                            } else {
                                longValue3 = d;
                            }
                            Bitmap r = jaa.r(str3, (long) (longValue3 * 1000.0d), null, true);
                            if (r != null) {
                                ad4.G(i5);
                                File J = ad4.J(this.n, null, true, true);
                                if (J != null) {
                                    if (f21.a) {
                                        fd4.d("delete file " + J);
                                    }
                                    J.delete();
                                }
                                ad4.G(i5);
                                File J2 = ad4.J(this.h, null, true, true);
                                if (J2 != null) {
                                    if (f21.a) {
                                        fd4.d("delete file " + J2);
                                    }
                                    J2.delete();
                                }
                                this.h = dp5.T(r, 800.0f, 800.0f, 80, 320, 320);
                                TLRPC.PhotoSize T = dp5.T(r, 150.0f, 150.0f, 80, 150, 150);
                                this.n = T;
                                if (T != null) {
                                    try {
                                        ad4.G(i5);
                                        Bitmap decodeFile = BitmapFactory.decodeFile(ad4.J(this.n, null, true, true).getAbsolutePath());
                                        dp5.z().K(new BitmapDrawable(decodeFile), this.n.location.volume_id + "_" + this.n.location.local_id + "@50_50", true);
                                    } catch (Throwable unused) {
                                    }
                                }
                            }
                            op7.f(i5).n(this, i13);
                            op7.f(i5).n(this, i11);
                            op7.f(i5).n(this, i12);
                            this.y = str3;
                            this.x = str3;
                            this.E = null;
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == i13 && ((s67) objArr[0]) == this.E && (eVar = this.a) != null) {
                    this.x = (String) objArr[1];
                    eVar.getFileLoader().g0(this.x, false, false, (int) this.E.r0.q, 33554432, false);
                    return;
                } else {
                    return;
                }
            }
            this.X = 1.0f;
            if (((String) objArr[0]).equals(this.w)) {
                op7.f(i5).n(this, i10);
                op7.f(i5).n(this, i9);
                op7.f(i5).n(this, i8);
                op7.f(i5).n(this, i7);
                this.w = null;
                if (i != i10 && i != i8) {
                    this.e.g0(null);
                    tp5 tp5Var3 = this.b;
                    if (tp5Var3 != null) {
                        tp5Var3.T();
                        return;
                    }
                    return;
                }
                r(false, dp5.G(this.F, null, 800.0f, 800.0f, true), null);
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
            op7.f(i5).n(this, i6);
            op7.f(i5).n(this, i3);
            op7.f(i5).n(this, i4);
            if (i == i6 && (tp5Var = this.b) != null) {
                tp5Var.U(this.N, this.O, this.Q, this.y, this.h, this.n, this.s, this.P);
            }
            b();
        }
    }

    public final void e(ArrayList arrayList, boolean z) {
        s67 s67Var;
        boolean z2;
        Bitmap G;
        if (!arrayList.isEmpty()) {
            iaa iaaVar = (iaa) arrayList.get(0);
            Bitmap bitmap = null;
            if ((iaaVar.o || iaaVar.k != null) && !iaaVar.p) {
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.id = 0;
                tL_message.message = "";
                tL_message.media = new TLRPC.TL_messageMediaEmpty();
                tL_message.action = new TLRPC.TL_messageActionEmpty();
                tL_message.dialog_id = 0L;
                s67Var = new s67(aec.t0, tL_message, false, false);
                s67Var.k.attachPath = new File(ad4.z(4), rha.p() + "_avatar.mp4").getAbsolutePath();
                s67Var.r0 = iaaVar.k;
                s67Var.s = iaaVar.v;
                bitmap = dp5.G(iaaVar.e, null, 800.0f, 800.0f, true);
            } else {
                String str = iaaVar.c;
                if (str != null) {
                    G = dp5.G(str, null, 800.0f, 800.0f, true);
                } else {
                    pq6 pq6Var = iaaVar.l;
                    if (pq6Var != null) {
                        TLRPC.Photo photo = pq6Var.K;
                        ImageReceiver imageReceiver = this.e;
                        int i = this.d;
                        if (photo != null) {
                            TLRPC.PhotoSize w = ad4.w(photo.sizes, hm.Y0(false), false, null, false);
                            if (w != null) {
                                ad4.G(i);
                                File J = ad4.J(w, null, true, true);
                                this.F = J.getAbsolutePath();
                                if (!J.exists()) {
                                    ad4.G(i);
                                    J = ad4.J(w, null, false, true);
                                    if (!J.exists()) {
                                        J = null;
                                    }
                                }
                                if (J != null) {
                                    G = dp5.G(J.getAbsolutePath(), null, 800.0f, 800.0f, true);
                                } else {
                                    op7.f(i).a(this, op7.Y1);
                                    op7.f(i).a(this, op7.Z1);
                                    this.w = ad4.r(null, w.location);
                                    imageReceiver.d0(ep5.i(w, iaaVar.l.K), null, null, "jpg", null, 1);
                                }
                            }
                            G = null;
                        } else if (pq6Var.C != null) {
                            File file = new File(ad4.z(4), Utilities.a(iaaVar.l.C) + "." + dp5.x(iaaVar.l.C, "jpg"));
                            this.F = file.getAbsolutePath();
                            if (file.exists() && file.length() != 0) {
                                G = dp5.G(file.getAbsolutePath(), null, 800.0f, 800.0f, true);
                            } else {
                                this.w = iaaVar.l.C;
                                op7.f(i).a(this, op7.R1);
                                op7.f(i).a(this, op7.S1);
                                imageReceiver.e0(iaaVar.l.C, null, null, "jpg", 1L);
                            }
                        }
                    }
                    z2 = z;
                    s67Var = null;
                    r(z2, bitmap, s67Var);
                }
                s67Var = null;
                bitmap = G;
            }
            z2 = z;
            r(z2, bitmap, s67Var);
        }
    }

    public final boolean f(Dialog dialog) {
        o22 o22Var = this.c;
        if (o22Var == null || dialog != o22Var) {
            return false;
        }
        o22Var.d2.c0(false);
        this.c.H();
        this.c.d2.g0(true);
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
                    o(this.f, null, hm.N0(this.f), false);
                    hm.e(this.f);
                    this.f = null;
                    return;
                } else if (i == 14) {
                    if (intent != null && intent.getData() != null) {
                        hm.c3(new hi5(this, intent.getData(), (byte) 10));
                        return;
                    }
                    return;
                } else if (i == 15) {
                    p(this.f, null, true);
                    hm.e(this.f);
                    this.f = null;
                    return;
                } else {
                    return;
                }
            }
            d();
            o22 o22Var = this.c;
            if (o22Var != null) {
                o22Var.d2.k0(i, intent, this.f);
            }
            this.f = null;
        }
    }

    public final void i() {
        o22 o22Var = this.c;
        if (o22Var != null) {
            o22Var.h1();
        }
    }

    public final void j(int i, String[] strArr, int[] iArr) {
        o22 o22Var = this.c;
        if (o22Var != null) {
            if (i == 17) {
                o22Var.d2.V(false);
                this.c.d2.a0();
            } else if (i == 4) {
                o22Var.d2.a0();
            }
        }
    }

    public final void k() {
        o22 o22Var = this.c;
        if (o22Var != null) {
            o22Var.i1();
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
                File q0 = hm.q0(null, false);
                if (q0 != null) {
                    if (Build.VERSION.SDK_INT >= 24) {
                        Activity parentActivity = this.a.getParentActivity();
                        a.d();
                        intent.putExtra("output", FileProvider.c(parentActivity, "org.telegram.messenger.beta.provider", q0));
                        intent.addFlags(2);
                        intent.addFlags(1);
                    } else {
                        intent.putExtra("output", Uri.fromFile(q0));
                    }
                    this.f = q0.getAbsolutePath();
                }
                this.a.startActivityForResult(intent, 13);
            } catch (Exception e) {
                fd4.g(e, true);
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
        fa8 fa8Var = new fa8(i, false, false, null);
        fa8Var.F = this.K;
        fa8Var.Y = new ci4(this, (byte) 9);
        this.a.presentFragment(fa8Var);
    }

    public final void n(boolean z, Runnable runnable, DialogInterface.OnDismissListener onDismissListener, int i) {
        gy0 gy0Var;
        e eVar = this.a;
        if (eVar != null && eVar.getParentActivity() != null) {
            this.U = false;
            this.V = i;
            boolean z2 = this.H;
            e eVar2 = this.a;
            if (z2) {
                if (eVar2 != null && eVar2.getParentActivity() != null) {
                    d();
                    o22 o22Var = this.c;
                    o22Var.R3 = this.I;
                    o22Var.u1(1, false);
                    this.c.d2.getClass();
                    ChatAttachAlertPhotoLayout.i0();
                    this.c.a1();
                    o22 o22Var2 = this.c;
                    o22Var2.I0 = onDismissListener;
                    byte b = this.V;
                    if (b != 0) {
                        o22Var2.K1 = new sp5(b, this.M);
                    }
                    this.a.showDialog(o22Var2);
                    return;
                }
                return;
            }
            my0 i2 = um8.i(eVar2.getParentActivity(), false, 1, null);
            if (i == 1) {
                i2.P = nd6.a0("SetPhotoFor", null, 2131745214, this.M.first_name);
                i2.Q = true;
            } else if (i == 2) {
                i2.P = nd6.a0("SuggestPhotoFor", null, 2131744027, this.M.first_name);
                i2.Q = true;
            } else {
                i2.P = nd6.M0(2131752056, null);
                i2.Q = true;
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            b10.s(null, 2131752046, arrayList, 2131232092, arrayList2);
            arrayList3.add(0);
            if (this.R) {
                b10.s(null, 2131752053, arrayList, 2131232424, arrayList2);
                arrayList3.add(4);
            }
            b10.s(null, 2131752061, arrayList, 2131232298, arrayList2);
            arrayList3.add(1);
            if (this.K) {
                b10.s(null, 2131752059, arrayList, 2131232360, arrayList2);
                arrayList3.add(2);
            }
            if (z) {
                b10.s(null, 2131751447, arrayList, 2131232114, arrayList2);
                arrayList3.add(3);
            }
            int[] iArr = new int[arrayList2.size()];
            int size = arrayList2.size();
            for (int i3 = 0; i3 < size; i3++) {
                iArr[i3] = ((Integer) arrayList2.get(i3)).intValue();
            }
            pp5 pp5Var = new pp5(this, arrayList3, runnable, (byte) 0);
            i2.M = (CharSequence[]) arrayList.toArray(new CharSequence[0]);
            i2.N = iArr;
            i2.L = pp5Var;
            i2.I0 = onDismissListener;
            this.a.showDialog(i2);
            if (z) {
                int i4 = brb.q7;
                int w0 = brb.w0(null, i4, false);
                int i5 = brb.p7;
                i2.x0(arrayList.size() - 1, w0, brb.w0(null, i5, false));
                int size2 = arrayList.size() - 1;
                if (size2 >= 0 && size2 < i2.x0.size() && (gy0Var = (gy0) i2.x0.get(size2)) != null && gy0Var.getTextView() != null && gy0Var.getImageView() != null) {
                    asb.X(gy0Var.getTextView(), i4, null);
                    asb.s(gy0Var.getImageView(), i5, null, PorterDuff.Mode.MULTIPLY);
                }
            }
        }
    }

    public final void o(String str, String str2, Pair pair, boolean z) {
        ArrayList arrayList = new ArrayList();
        lq6 lq6Var = new lq6(0, str, ((Integer) pair.first).intValue(), false, 0, 0);
        lq6Var.m(pair);
        lq6Var.b = z;
        lq6Var.c = str2;
        arrayList.add(lq6Var);
        PhotoViewer.r0().T1(null, this.a, null);
        PhotoViewer.r0().o1(arrayList, 0, 1, false, new rp5(this, arrayList), null);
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
        sb8 sb8Var = new sb8(0, null, hashMap, arrayList, 1, false, null, this.S);
        ?? obj = new Object();
        obj.d = this;
        obj.b = hashMap;
        obj.c = arrayList;
        sb8Var.t0 = obj;
        sb8Var.k0(1, false);
        sb8Var.q0 = this.b.getInitialSearchString();
        boolean z = this.T;
        e eVar = this.a;
        if (z) {
            eVar.showAsSheet(sb8Var);
        } else {
            eVar.presentFragment(sb8Var);
        }
    }

    public final void r(boolean z, Bitmap bitmap, s67 s67Var) {
        TLRPC.VideoSize videoSize;
        if (bitmap != null) {
            this.O = null;
            this.N = null;
            this.E = null;
            this.y = null;
            if (s67Var == null) {
                videoSize = null;
            } else {
                videoSize = s67Var.s;
            }
            this.P = videoSize;
            this.h = dp5.T(bitmap, 800.0f, 800.0f, 80, 320, 320);
            TLRPC.PhotoSize T = dp5.T(bitmap, 150.0f, 150.0f, 80, 150, 150);
            this.n = T;
            if (T != null) {
                try {
                    ad4.G(this.d);
                    Bitmap decodeFile = BitmapFactory.decodeFile(ad4.J(this.n, null, true, true).getAbsolutePath());
                    this.r = decodeFile;
                    dp5.z().K(new BitmapDrawable(decodeFile), this.n.location.volume_id + "_" + this.n.location.local_id + "@50_50", true);
                } catch (Throwable unused) {
                }
            }
            bitmap.recycle();
            if (this.h != null) {
                aec.h(this.d).u(false);
                StringBuilder sb = new StringBuilder();
                sb.append(ad4.z(4));
                sb.append("/");
                sb.append(this.h.location.volume_id);
                sb.append("_");
                this.w = mk9.l(sb, this.h.location.local_id, ".jpg");
                if (this.L) {
                    if (s67Var != null && s67Var.r0 != null) {
                        if (this.J && !ye7.t1(this.d).m4.L0.f) {
                            tp5 tp5Var = this.b;
                            if (tp5Var != null) {
                                tp5Var.O(z, true);
                            }
                            tp5 tp5Var2 = this.b;
                            if (tp5Var2 != null) {
                                tp5Var2.U(null, null, 0.0d, null, this.h, this.n, this.s, null);
                                this.b.U(null, null, this.Q, this.y, this.h, this.n, this.s, this.P);
                                b();
                                return;
                            }
                            return;
                        }
                        this.E = s67Var;
                        qhc qhcVar = s67Var.r0;
                        long j = qhcVar.a;
                        if (j < 0) {
                            j = 0;
                        }
                        this.Q = (qhcVar.c - j) / 1000000.0d;
                        qhcVar.Y = false;
                        op7.f(this.d).a(this, op7.a2);
                        op7.f(this.d).a(this, op7.c2);
                        op7.f(this.d).a(this, op7.b2);
                        MediaController.z().j0(s67Var, true, true, false);
                        this.w = null;
                        tp5 tp5Var3 = this.b;
                        if (tp5Var3 != null) {
                            tp5Var3.O(z, true);
                        }
                        this.s = true;
                    } else {
                        tp5 tp5Var4 = this.b;
                        if (tp5Var4 != null) {
                            tp5Var4.O(z, false);
                        }
                        this.s = false;
                    }
                    op7.f(this.d).a(this, op7.U1);
                    op7.f(this.d).a(this, op7.W1);
                    op7.f(this.d).a(this, op7.V1);
                    if (this.w != null) {
                        ad4.G(this.d).h0(false, 16777216, this.w, true);
                    }
                }
                tp5 tp5Var5 = this.b;
                if (tp5Var5 != null) {
                    tp5Var5.U(null, null, 0.0d, null, this.h, this.n, this.s, null);
                }
            }
        }
    }

    public final void s(lq6 lq6Var) {
        Bitmap G;
        String str = lq6Var.h;
        if (str == null) {
            str = lq6Var.I;
        }
        s67 s67Var = null;
        if ((lq6Var.b || lq6Var.s != null) && !lq6Var.d()) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.id = 0;
            tL_message.message = "";
            tL_message.media = new TLRPC.TL_messageMediaEmpty();
            tL_message.action = new TLRPC.TL_messageActionEmpty();
            tL_message.dialog_id = 0L;
            s67 s67Var2 = new s67(aec.t0, tL_message, false, false);
            TLRPC.Message message = s67Var2.k;
            File z = ad4.z(4);
            message.attachPath = new File(z, rha.p() + "_avatar.mp4").getAbsolutePath();
            s67Var2.r0 = lq6Var.s;
            s67Var2.s = lq6Var.S;
            G = dp5.G(lq6Var.c, null, 800.0f, 800.0f, true);
            s67Var = s67Var2;
        } else {
            G = dp5.G(str, null, 800.0f, 800.0f, true);
        }
        r(false, G, s67Var);
    }
}
