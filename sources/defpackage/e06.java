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
public final class e06 implements a38 {
    public vh7 H;
    public String I;
    public boolean J;
    public boolean L;
    public final boolean M;
    public TLRPC.User P;
    public TLRPC.InputFile Q;
    public TLRPC.InputFile R;
    public TLRPC.VideoSize S;
    public double T;
    public final boolean U;
    public boolean V;
    public boolean W;
    public boolean X;
    public byte Y;
    public final byte Z;
    public e a;
    public float a0;
    public d06 b;
    public t42 c;
    public String f;
    public TLRPC.PhotoSize h;
    public TLRPC.PhotoSize n;
    public Bitmap r;
    public boolean s;
    public String w;
    public String x;
    public String y;
    public final int d = mfe.w0;
    public boolean K = true;
    public boolean N = true;
    public boolean O = true;
    public final ImageReceiver e = new ImageReceiver(null);

    public e06(int i, boolean z, boolean z2) {
        this.U = z;
        this.M = z2;
        this.Z = i;
    }

    public final void a() {
        this.X = true;
        String str = this.w;
        int i = this.d;
        if (str != null) {
            hk4.I(i).b(this.w, false);
        }
        if (this.x != null) {
            hk4.I(i).b(this.x, false);
        }
        d06 d06Var = this.b;
        if (d06Var != null) {
            d06Var.a0();
        }
    }

    public final void b() {
        this.w = null;
        this.x = null;
        this.y = null;
        this.H = null;
        if (this.J) {
            this.e.f0(null);
            this.a = null;
            this.b = null;
        }
    }

    public final void c() {
        this.X = false;
        if (this.w == null && this.x == null && this.H == null) {
            this.a = null;
            this.b = null;
        } else {
            this.J = true;
        }
        t42 t42Var = this.c;
        if (t42Var != null) {
            t42Var.d();
            this.c.C0();
        }
    }

    public final void d() {
        byte b;
        pi0 pi0Var;
        boolean z;
        e eVar = this.a;
        if (eVar != null && eVar.getParentActivity() != null) {
            t42 t42Var = this.c;
            if (t42Var == null) {
                t42 t42Var2 = new t42(this.a.getParentActivity(), this.a, this.V, this.W);
                this.c = t42Var2;
                if (this.U) {
                    b = 2;
                } else {
                    b = 1;
                }
                d06 d06Var = this.b;
                if (d06Var != null && d06Var.A()) {
                    d06 d06Var2 = this.b;
                    Objects.requireNonNull(d06Var2);
                    pi0Var = new pi0(d06Var2, (byte) 3);
                } else {
                    pi0Var = null;
                }
                t42Var2.c2 = b;
                t42Var2.d2 = pi0Var;
                t42Var2.e2 = false;
                h42 h42Var = t42Var2.K1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = t42Var2.s1;
                if (h42Var == null || h42Var == chatAttachAlertPhotoLayout) {
                    t42Var2.E2.setVisibility(8);
                }
                byte b2 = t42Var2.c2;
                vz0 vz0Var = t42Var2.y2;
                if (b2 == 2) {
                    vz0Var.setText(qo6.M0(2131752044, null));
                } else {
                    vz0Var.setText(qo6.M0(2131752046, null));
                }
                if (chatAttachAlertPhotoLayout != null) {
                    t42 t42Var3 = chatAttachAlertPhotoLayout.d;
                    if (t42Var3.c2 != 0 && !t42Var3.J0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    chatAttachAlertPhotoLayout.E1 = z;
                }
                t42Var = this.c;
                t42Var.g3 = new a06(this);
                t42Var.Y0 = this;
            }
            vz0 vz0Var2 = t42Var.y2;
            byte b3 = this.Y;
            if (b3 == 1) {
                vz0Var2.setText(qo6.a0("SetPhotoFor", null, 2131745074, this.P.first_name));
            } else if (b3 == 2) {
                vz0Var2.setText(qo6.a0("SuggestPhotoFor", null, 2131743855, this.P.first_name));
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        d06 d06Var;
        e eVar;
        String str;
        int i3 = e38.Y1;
        int i4 = e38.X1;
        int i5 = this.d;
        int i6 = e38.W1;
        if (i != i6 && i != i4) {
            if (i == i3) {
                String str2 = (String) objArr[0];
                if (this.H != null) {
                    str = this.x;
                } else {
                    str = this.w;
                }
                if (this.b != null && str2.equals(str)) {
                    float min = Math.min(1.0f, ((float) ((Long) objArr[1]).longValue()) / ((float) ((Long) objArr[2]).longValue()));
                    d06 d06Var2 = this.b;
                    this.a0 = min;
                    d06Var2.L(min);
                    return;
                }
                return;
            }
            int i7 = e38.U1;
            int i8 = e38.T1;
            int i9 = e38.b2;
            int i10 = e38.a2;
            if (i != i10 && i != i9 && i != i8 && i != i7) {
                int i11 = e38.e2;
                int i12 = e38.d2;
                int i13 = e38.c2;
                if (i == i11) {
                    if (((vh7) objArr[0]) == this.H && this.a != null) {
                        e38.f(i5).n(this, i13);
                        e38.f(i5).n(this, i11);
                        e38.f(i5).n(this, i12);
                        b();
                        return;
                    }
                    return;
                } else if (i == i12) {
                    if (((vh7) objArr[0]) == this.H && this.a != null) {
                        String str3 = (String) objArr[1];
                        long longValue = ((Long) objArr[2]).longValue();
                        long longValue2 = ((Long) objArr[3]).longValue();
                        this.a.getFileLoader().p(str3, false, longValue, longValue2, null);
                        if (longValue2 != 0) {
                            double longValue3 = ((Long) objArr[5]).longValue() / 1000000.0d;
                            double d = this.T;
                            if (d > longValue3) {
                                this.T = longValue3;
                            } else {
                                longValue3 = d;
                            }
                            Bitmap r = wpa.r(str3, (long) (longValue3 * 1000.0d), null, true);
                            if (r != null) {
                                hk4.I(i5);
                                File M = hk4.M(this.n, null, true, true);
                                if (M != null) {
                                    if (a41.a) {
                                        mk4.d("delete file " + M);
                                    }
                                    M.delete();
                                }
                                hk4.I(i5);
                                File M2 = hk4.M(this.h, null, true, true);
                                if (M2 != null) {
                                    if (a41.a) {
                                        mk4.d("delete file " + M2);
                                    }
                                    M2.delete();
                                }
                                this.h = nz5.U(r, 800.0f, 800.0f, 80, 320, 320);
                                TLRPC.PhotoSize U = nz5.U(r, 150.0f, 150.0f, 80, 150, 150);
                                this.n = U;
                                if (U != null) {
                                    try {
                                        hk4.I(i5);
                                        Bitmap decodeFile = BitmapFactory.decodeFile(hk4.M(this.n, null, true, true).getAbsolutePath());
                                        nz5.z().L(new BitmapDrawable(decodeFile), this.n.location.volume_id + "_" + this.n.location.local_id + "@50_50", true);
                                    } catch (Throwable unused) {
                                    }
                                }
                            }
                            e38.f(i5).n(this, i13);
                            e38.f(i5).n(this, i11);
                            e38.f(i5).n(this, i12);
                            this.y = str3;
                            this.x = str3;
                            this.H = null;
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == i13 && ((vh7) objArr[0]) == this.H && (eVar = this.a) != null) {
                    this.x = (String) objArr[1];
                    eVar.getFileLoader().j0(this.x, false, false, (int) this.H.r0.q, 33554432, false);
                    return;
                } else {
                    return;
                }
            }
            this.a0 = 1.0f;
            if (((String) objArr[0]).equals(this.w)) {
                e38.f(i5).n(this, i10);
                e38.f(i5).n(this, i9);
                e38.f(i5).n(this, i8);
                e38.f(i5).n(this, i7);
                this.w = null;
                if (i != i10 && i != i8) {
                    this.e.f0(null);
                    d06 d06Var3 = this.b;
                    if (d06Var3 != null) {
                        d06Var3.a0();
                        return;
                    }
                    return;
                }
                r(false, nz5.H(this.I, null, 800.0f, 800.0f, true), null);
                return;
            }
            return;
        }
        String str4 = (String) objArr[0];
        if (str4.equals(this.w)) {
            this.w = null;
            if (i == i6) {
                this.Q = (TLRPC.InputFile) objArr[1];
            }
        } else if (str4.equals(this.x)) {
            this.x = null;
            if (i == i6) {
                this.R = (TLRPC.InputFile) objArr[1];
            }
        } else {
            return;
        }
        if (this.w == null && this.x == null && this.H == null) {
            if (i == i6) {
                this.a0 = 1.0f;
            }
            e38.f(i5).n(this, i6);
            e38.f(i5).n(this, i3);
            e38.f(i5).n(this, i4);
            if (i == i6 && (d06Var = this.b) != null) {
                d06Var.b0(this.Q, this.R, this.T, this.y, this.h, this.n, this.s, this.S);
            }
            b();
        }
    }

    public final void e(ArrayList arrayList, boolean z) {
        vh7 vh7Var;
        boolean z2;
        Bitmap H;
        if (!arrayList.isEmpty()) {
            vpa vpaVar = (vpa) arrayList.get(0);
            Bitmap bitmap = null;
            if ((vpaVar.o || vpaVar.k != null) && !vpaVar.p) {
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.id = 0;
                tL_message.message = "";
                tL_message.media = new TLRPC.TL_messageMediaEmpty();
                tL_message.action = new TLRPC.TL_messageActionEmpty();
                tL_message.dialog_id = 0L;
                vh7Var = new vh7(mfe.w0, tL_message, false, false);
                vh7Var.k.attachPath = new File(hk4.B(4), pxa.p() + "_avatar.mp4").getAbsolutePath();
                vh7Var.r0 = vpaVar.k;
                vh7Var.s = vpaVar.v;
                bitmap = nz5.H(vpaVar.e, null, 800.0f, 800.0f, true);
            } else {
                String str = vpaVar.c;
                if (str != null) {
                    H = nz5.H(str, null, 800.0f, 800.0f, true);
                } else {
                    x17 x17Var = vpaVar.l;
                    if (x17Var != null) {
                        TLRPC.Photo photo = x17Var.K;
                        ImageReceiver imageReceiver = this.e;
                        int i = this.d;
                        if (photo != null) {
                            TLRPC.PhotoSize y = hk4.y(photo.sizes, an.b1(false), false, null, false);
                            if (y != null) {
                                hk4.I(i);
                                File M = hk4.M(y, null, true, true);
                                this.I = M.getAbsolutePath();
                                if (!M.exists()) {
                                    hk4.I(i);
                                    M = hk4.M(y, null, false, true);
                                    if (!M.exists()) {
                                        M = null;
                                    }
                                }
                                if (M != null) {
                                    H = nz5.H(M.getAbsolutePath(), null, 800.0f, 800.0f, true);
                                } else {
                                    e38.f(i).a(this, e38.a2);
                                    e38.f(i).a(this, e38.b2);
                                    this.w = hk4.t(null, y.location);
                                    imageReceiver.c0(oz5.i(y, vpaVar.l.K), null, null, "jpg", null, 1);
                                }
                            }
                            H = null;
                        } else if (x17Var.C != null) {
                            File file = new File(hk4.B(4), Utilities.a(vpaVar.l.C) + "." + nz5.x(vpaVar.l.C, "jpg"));
                            this.I = file.getAbsolutePath();
                            if (file.exists() && file.length() != 0) {
                                H = nz5.H(file.getAbsolutePath(), null, 800.0f, 800.0f, true);
                            } else {
                                this.w = vpaVar.l.C;
                                e38.f(i).a(this, e38.T1);
                                e38.f(i).a(this, e38.U1);
                                imageReceiver.d0(vpaVar.l.C, null, null, "jpg", 1L);
                            }
                        }
                    }
                    z2 = z;
                    vh7Var = null;
                    r(z2, bitmap, vh7Var);
                }
                vh7Var = null;
                bitmap = H;
            }
            z2 = z;
            r(z2, bitmap, vh7Var);
        }
    }

    public final boolean f(Dialog dialog) {
        t42 t42Var = this.c;
        if (t42Var == null || dialog != t42Var) {
            return false;
        }
        t42Var.s1.r0(false);
        this.c.d();
        this.c.s1.A0(true);
        return true;
    }

    public final boolean g() {
        if (this.w == null && this.x == null && this.H == null) {
            return false;
        }
        return true;
    }

    public final void h(int i, int i2, Intent intent) {
        if (i2 == -1) {
            if (i != 0 && i != 2) {
                if (i == 13) {
                    this.a.getParentActivity().overridePendingTransition(2130771980, 2130771981);
                    PhotoViewer.s0().U1(null, this.a, null);
                    o(this.f, null, an.P0(this.f), false);
                    an.e(this.f);
                    this.f = null;
                    return;
                } else if (i == 14) {
                    if (intent != null && intent.getData() != null) {
                        an.h3(new xe5(this, intent.getData(), (byte) 22));
                        return;
                    }
                    return;
                } else if (i == 15) {
                    p(this.f, null, true);
                    an.e(this.f);
                    this.f = null;
                    return;
                } else {
                    return;
                }
            }
            d();
            t42 t42Var = this.c;
            if (t42Var != null) {
                t42Var.s1.F0(i, intent, this.f);
            }
            this.f = null;
        }
    }

    public final void i() {
        t42 t42Var = this.c;
        if (t42Var != null) {
            t42Var.F0();
        }
    }

    public final void j(int i, String[] strArr, int[] iArr) {
        t42 t42Var = this.c;
        if (t42Var != null) {
            if (i == 17) {
                t42Var.s1.l0(false);
                this.c.s1.p0();
            } else if (i == 4) {
                t42Var.s1.p0();
            }
        }
    }

    public final void k() {
        t42 t42Var = this.c;
        if (t42Var != null) {
            t42Var.G0();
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
                File r0 = an.r0(null, false);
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
                mk4.g(e, true);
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
        if (this.U) {
            i = 3;
        } else {
            i = 1;
        }
        no8 no8Var = new no8(i, false, false, null);
        no8Var.I = this.N;
        no8Var.b0 = new zo4(this, (byte) 9);
        this.a.presentFragment(no8Var);
    }

    public final void n(boolean z, Runnable runnable, DialogInterface.OnDismissListener onDismissListener, int i) {
        xz0 xz0Var;
        e eVar = this.a;
        if (eVar != null && eVar.getParentActivity() != null) {
            this.X = false;
            this.Y = i;
            boolean z2 = this.K;
            e eVar2 = this.a;
            if (z2) {
                if (eVar2 != null && eVar2.getParentActivity() != null) {
                    d();
                    t42 t42Var = this.c;
                    t42Var.b3 = this.L;
                    t42Var.X0(1, false);
                    this.c.s1.getClass();
                    ChatAttachAlertPhotoLayout.D0();
                    this.c.v0();
                    t42 t42Var2 = this.c;
                    t42Var2.U = onDismissListener;
                    byte b = this.Y;
                    if (b != 0) {
                        t42Var2.U0 = new c06(b, this.P);
                    }
                    this.a.showDialog(t42Var2);
                    return;
                }
                return;
            }
            d01 j = g19.j(eVar2.getParentActivity(), false, 1, null);
            if (i == 1) {
                j.R = qo6.a0("SetPhotoFor", null, 2131745074, this.P.first_name);
                j.S = true;
            } else if (i == 2) {
                j.R = qo6.a0("SuggestPhotoFor", null, 2131743855, this.P.first_name);
                j.S = true;
            } else {
                j.R = qo6.M0(2131752046, null);
                j.S = true;
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            w50.t(null, 2131752036, arrayList, 2131232101, arrayList2);
            arrayList3.add(0);
            if (this.U) {
                w50.t(null, 2131752043, arrayList, 2131232433, arrayList2);
                arrayList3.add(4);
            }
            w50.t(null, 2131752051, arrayList, 2131232307, arrayList2);
            arrayList3.add(1);
            if (this.N) {
                w50.t(null, 2131752049, arrayList, 2131232369, arrayList2);
                arrayList3.add(2);
            }
            if (z) {
                w50.t(null, 2131751437, arrayList, 2131232123, arrayList2);
                arrayList3.add(3);
            }
            int[] iArr = new int[arrayList2.size()];
            int size = arrayList2.size();
            for (int i2 = 0; i2 < size; i2++) {
                iArr[i2] = ((Integer) arrayList2.get(i2)).intValue();
            }
            zz5 zz5Var = new zz5(this, arrayList3, runnable, (byte) 0);
            j.O = (CharSequence[]) arrayList.toArray(new CharSequence[0]);
            j.P = iArr;
            j.N = zz5Var;
            j.J0 = onDismissListener;
            this.a.showDialog(j);
            if (z) {
                int i3 = ord.k7;
                int v0 = ord.v0(null, i3, false);
                int i4 = ord.j7;
                j.t0(arrayList.size() - 1, v0, ord.v0(null, i4, false));
                int size2 = arrayList.size() - 1;
                if (size2 >= 0 && size2 < j.y0.size() && (xz0Var = (xz0) j.y0.get(size2)) != null && xz0Var.getTextView() != null && xz0Var.getImageView() != null) {
                    qsd.X(xz0Var.getTextView(), i3, null);
                    qsd.s(xz0Var.getImageView(), i4, null, PorterDuff.Mode.MULTIPLY);
                }
            }
        }
    }

    public final void o(String str, String str2, Pair pair, boolean z) {
        ArrayList arrayList = new ArrayList();
        t17 t17Var = new t17(0, str, ((Integer) pair.first).intValue(), false, 0, 0);
        t17Var.m(pair);
        t17Var.b = z;
        t17Var.c = str2;
        arrayList.add(t17Var);
        PhotoViewer.s0().U1(null, this.a, null);
        PhotoViewer.s0().p1(arrayList, 0, 1, false, new b06(this, arrayList), null);
        PhotoViewer.s0().T = true;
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
        bq8 bq8Var = new bq8(0, null, hashMap, arrayList, 1, false, null, this.V);
        ?? obj = new Object();
        obj.d = this;
        obj.b = hashMap;
        obj.c = arrayList;
        bq8Var.w0 = obj;
        bq8Var.s0(1, false);
        bq8Var.t0 = this.b.getInitialSearchString();
        boolean z = this.W;
        e eVar = this.a;
        if (z) {
            eVar.showAsSheet(bq8Var);
        } else {
            eVar.presentFragment(bq8Var);
        }
    }

    public final void r(boolean z, Bitmap bitmap, vh7 vh7Var) {
        TLRPC.VideoSize videoSize;
        if (bitmap != null) {
            this.R = null;
            this.Q = null;
            this.H = null;
            this.y = null;
            if (vh7Var == null) {
                videoSize = null;
            } else {
                videoSize = vh7Var.s;
            }
            this.S = videoSize;
            this.h = nz5.U(bitmap, 800.0f, 800.0f, 80, 320, 320);
            TLRPC.PhotoSize U = nz5.U(bitmap, 150.0f, 150.0f, 80, 150, 150);
            this.n = U;
            if (U != null) {
                try {
                    hk4.I(this.d);
                    Bitmap decodeFile = BitmapFactory.decodeFile(hk4.M(this.n, null, true, true).getAbsolutePath());
                    this.r = decodeFile;
                    nz5.z().L(new BitmapDrawable(decodeFile), this.n.location.volume_id + "_" + this.n.location.local_id + "@50_50", true);
                } catch (Throwable unused) {
                }
            }
            bitmap.recycle();
            if (this.h != null) {
                mfe.h(this.d).u(false);
                StringBuilder sb = new StringBuilder();
                sb.append(hk4.B(4));
                sb.append("/");
                sb.append(this.h.location.volume_id);
                sb.append("_");
                this.w = ayb.j(sb, this.h.location.local_id, ".jpg");
                if (this.O) {
                    if (vh7Var != null && vh7Var.r0 != null) {
                        if (this.M && !kq7.w1(this.d).r4.U0.f) {
                            d06 d06Var = this.b;
                            if (d06Var != null) {
                                d06Var.U(z, true);
                            }
                            d06 d06Var2 = this.b;
                            if (d06Var2 != null) {
                                d06Var2.b0(null, null, 0.0d, null, this.h, this.n, this.s, null);
                                this.b.b0(null, null, this.T, this.y, this.h, this.n, this.s, this.S);
                                b();
                                return;
                            }
                            return;
                        }
                        this.H = vh7Var;
                        sje sjeVar = vh7Var.r0;
                        long j = sjeVar.a;
                        if (j < 0) {
                            j = 0;
                        }
                        this.T = (sjeVar.c - j) / 1000000.0d;
                        sjeVar.Z = false;
                        e38.f(this.d).a(this, e38.c2);
                        e38.f(this.d).a(this, e38.e2);
                        e38.f(this.d).a(this, e38.d2);
                        MediaController.x().e0(vh7Var, true, true, false);
                        this.w = null;
                        d06 d06Var3 = this.b;
                        if (d06Var3 != null) {
                            d06Var3.U(z, true);
                        }
                        this.s = true;
                    } else {
                        d06 d06Var4 = this.b;
                        if (d06Var4 != null) {
                            d06Var4.U(z, false);
                        }
                        this.s = false;
                    }
                    e38.f(this.d).a(this, e38.W1);
                    e38.f(this.d).a(this, e38.Y1);
                    e38.f(this.d).a(this, e38.X1);
                    if (this.w != null) {
                        hk4.I(this.d).k0(false, 16777216, this.w, true);
                    }
                }
                d06 d06Var5 = this.b;
                if (d06Var5 != null) {
                    d06Var5.b0(null, null, 0.0d, null, this.h, this.n, this.s, null);
                }
            }
        }
    }

    public final void s(t17 t17Var) {
        Bitmap H;
        String str = t17Var.h;
        if (str == null) {
            str = t17Var.I;
        }
        vh7 vh7Var = null;
        if ((t17Var.b || t17Var.s != null) && !t17Var.d()) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.id = 0;
            tL_message.message = "";
            tL_message.media = new TLRPC.TL_messageMediaEmpty();
            tL_message.action = new TLRPC.TL_messageActionEmpty();
            tL_message.dialog_id = 0L;
            vh7 vh7Var2 = new vh7(mfe.w0, tL_message, false, false);
            TLRPC.Message message = vh7Var2.k;
            File B = hk4.B(4);
            message.attachPath = new File(B, pxa.p() + "_avatar.mp4").getAbsolutePath();
            vh7Var2.r0 = t17Var.s;
            vh7Var2.s = t17Var.S;
            H = nz5.H(t17Var.c, null, 800.0f, 800.0f, true);
            vh7Var = vh7Var2;
        } else {
            H = nz5.H(str, null, 800.0f, 800.0f, true);
        }
        r(false, H, vh7Var);
    }
}
