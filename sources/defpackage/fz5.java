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
public final class fz5 implements r18 {
    public ug7 H;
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
    public ez5 b;
    public d42 c;
    public String f;
    public TLRPC.PhotoSize h;
    public TLRPC.PhotoSize n;
    public Bitmap r;
    public boolean s;
    public String w;
    public String x;
    public String y;
    public final int d = ztc.w0;
    public boolean K = true;
    public boolean N = true;
    public boolean O = true;
    public final ImageReceiver e = new ImageReceiver(null);

    public fz5(int i, boolean z, boolean z2) {
        this.U = z;
        this.M = z2;
        this.Z = i;
    }

    public final void a() {
        this.X = true;
        String str = this.w;
        int i = this.d;
        if (str != null) {
            kj4.H(i).b(this.w, false);
        }
        if (this.x != null) {
            kj4.H(i).b(this.x, false);
        }
        ez5 ez5Var = this.b;
        if (ez5Var != null) {
            ez5Var.a0();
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
        d42 d42Var = this.c;
        if (d42Var != null) {
            d42Var.d();
            this.c.C0();
        }
    }

    public final void d() {
        byte b;
        rh0 rh0Var;
        boolean z;
        e eVar = this.a;
        if (eVar != null && eVar.getParentActivity() != null) {
            d42 d42Var = this.c;
            if (d42Var == null) {
                d42 d42Var2 = new d42(this.a.getParentActivity(), this.a, this.V, this.W);
                this.c = d42Var2;
                if (this.U) {
                    b = 2;
                } else {
                    b = 1;
                }
                ez5 ez5Var = this.b;
                if (ez5Var != null && ez5Var.A()) {
                    ez5 ez5Var2 = this.b;
                    Objects.requireNonNull(ez5Var2);
                    rh0Var = new rh0(ez5Var2, (byte) 3);
                } else {
                    rh0Var = null;
                }
                d42Var2.c2 = b;
                d42Var2.d2 = rh0Var;
                d42Var2.e2 = false;
                r32 r32Var = d42Var2.K1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = d42Var2.s1;
                if (r32Var == null || r32Var == chatAttachAlertPhotoLayout) {
                    d42Var2.E2.setVisibility(8);
                }
                byte b2 = d42Var2.c2;
                bz0 bz0Var = d42Var2.y2;
                if (b2 == 2) {
                    bz0Var.setText(on6.M0(2131752080, null));
                } else {
                    bz0Var.setText(on6.M0(2131752082, null));
                }
                if (chatAttachAlertPhotoLayout != null) {
                    d42 d42Var3 = chatAttachAlertPhotoLayout.d;
                    if (d42Var3.c2 != 0 && !d42Var3.J0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    chatAttachAlertPhotoLayout.E1 = z;
                }
                d42Var = this.c;
                d42Var.g3 = new bz5(this);
                d42Var.Y0 = this;
            }
            bz0 bz0Var2 = d42Var.y2;
            byte b3 = this.Y;
            if (b3 == 1) {
                bz0Var2.setText(on6.a0("SetPhotoFor", null, 2131745116, this.P.first_name));
            } else if (b3 == 2) {
                bz0Var2.setText(on6.a0("SuggestPhotoFor", null, 2131743926, this.P.first_name));
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ez5 ez5Var;
        e eVar;
        String str;
        int i3 = v18.Y1;
        int i4 = v18.X1;
        int i5 = this.d;
        int i6 = v18.W1;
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
                    ez5 ez5Var2 = this.b;
                    this.a0 = min;
                    ez5Var2.M(min);
                    return;
                }
                return;
            }
            int i7 = v18.U1;
            int i8 = v18.T1;
            int i9 = v18.b2;
            int i10 = v18.a2;
            if (i != i10 && i != i9 && i != i8 && i != i7) {
                int i11 = v18.e2;
                int i12 = v18.d2;
                int i13 = v18.c2;
                if (i == i11) {
                    if (((ug7) objArr[0]) == this.H && this.a != null) {
                        v18.f(i5).n(this, i13);
                        v18.f(i5).n(this, i11);
                        v18.f(i5).n(this, i12);
                        b();
                        return;
                    }
                    return;
                } else if (i == i12) {
                    if (((ug7) objArr[0]) == this.H && this.a != null) {
                        String str3 = (String) objArr[1];
                        long longValue = ((Long) objArr[2]).longValue();
                        long longValue2 = ((Long) objArr[3]).longValue();
                        this.a.getFileLoader().o(str3, false, longValue, longValue2, null);
                        if (longValue2 != 0) {
                            double longValue3 = ((Long) objArr[5]).longValue() / 1000000.0d;
                            double d = this.T;
                            if (d > longValue3) {
                                this.T = longValue3;
                            } else {
                                longValue3 = d;
                            }
                            Bitmap r = noa.r(str3, (long) (longValue3 * 1000.0d), null, true);
                            if (r != null) {
                                kj4.H(i5);
                                File L = kj4.L(this.n, null, true, true);
                                if (L != null) {
                                    if (g31.a) {
                                        pj4.d("delete file " + L);
                                    }
                                    L.delete();
                                }
                                kj4.H(i5);
                                File L2 = kj4.L(this.h, null, true, true);
                                if (L2 != null) {
                                    if (g31.a) {
                                        pj4.d("delete file " + L2);
                                    }
                                    L2.delete();
                                }
                                this.h = py5.U(r, 800.0f, 800.0f, 80, 320, 320);
                                TLRPC.PhotoSize U = py5.U(r, 150.0f, 150.0f, 80, 150, 150);
                                this.n = U;
                                if (U != null) {
                                    try {
                                        kj4.H(i5);
                                        Bitmap decodeFile = BitmapFactory.decodeFile(kj4.L(this.n, null, true, true).getAbsolutePath());
                                        py5.z().L(new BitmapDrawable(decodeFile), this.n.location.volume_id + "_" + this.n.location.local_id + "@50_50", true);
                                    } catch (Throwable unused) {
                                    }
                                }
                            }
                            v18.f(i5).n(this, i13);
                            v18.f(i5).n(this, i11);
                            v18.f(i5).n(this, i12);
                            this.y = str3;
                            this.x = str3;
                            this.H = null;
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == i13 && ((ug7) objArr[0]) == this.H && (eVar = this.a) != null) {
                    this.x = (String) objArr[1];
                    eVar.getFileLoader().i0(this.x, false, false, (int) this.H.r0.q, 33554432, false);
                    return;
                } else {
                    return;
                }
            }
            this.a0 = 1.0f;
            if (((String) objArr[0]).equals(this.w)) {
                v18.f(i5).n(this, i10);
                v18.f(i5).n(this, i9);
                v18.f(i5).n(this, i8);
                v18.f(i5).n(this, i7);
                this.w = null;
                if (i != i10 && i != i8) {
                    this.e.f0(null);
                    ez5 ez5Var3 = this.b;
                    if (ez5Var3 != null) {
                        ez5Var3.a0();
                        return;
                    }
                    return;
                }
                r(false, py5.H(this.I, null, 800.0f, 800.0f, true), null);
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
            v18.f(i5).n(this, i6);
            v18.f(i5).n(this, i3);
            v18.f(i5).n(this, i4);
            if (i == i6 && (ez5Var = this.b) != null) {
                ez5Var.b0(this.Q, this.R, this.T, this.y, this.h, this.n, this.s, this.S);
            }
            b();
        }
    }

    public final void e(ArrayList arrayList, boolean z) {
        ug7 ug7Var;
        boolean z2;
        Bitmap H;
        if (!arrayList.isEmpty()) {
            moa moaVar = (moa) arrayList.get(0);
            Bitmap bitmap = null;
            if ((moaVar.o || moaVar.k != null) && !moaVar.p) {
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.id = 0;
                tL_message.message = "";
                tL_message.media = new TLRPC.TL_messageMediaEmpty();
                tL_message.action = new TLRPC.TL_messageActionEmpty();
                tL_message.dialog_id = 0L;
                ug7Var = new ug7(ztc.w0, tL_message, false, false);
                ug7Var.k.attachPath = new File(kj4.A(4), hwa.p() + "_avatar.mp4").getAbsolutePath();
                ug7Var.r0 = moaVar.k;
                ug7Var.s = moaVar.v;
                bitmap = py5.H(moaVar.e, null, 800.0f, 800.0f, true);
            } else {
                String str = moaVar.c;
                if (str != null) {
                    H = py5.H(str, null, 800.0f, 800.0f, true);
                } else {
                    t07 t07Var = moaVar.l;
                    if (t07Var != null) {
                        TLRPC.Photo photo = t07Var.K;
                        ImageReceiver imageReceiver = this.e;
                        int i = this.d;
                        if (photo != null) {
                            TLRPC.PhotoSize x = kj4.x(photo.sizes, cm.a1(false), false, null, false);
                            if (x != null) {
                                kj4.H(i);
                                File L = kj4.L(x, null, true, true);
                                this.I = L.getAbsolutePath();
                                if (!L.exists()) {
                                    kj4.H(i);
                                    L = kj4.L(x, null, false, true);
                                    if (!L.exists()) {
                                        L = null;
                                    }
                                }
                                if (L != null) {
                                    H = py5.H(L.getAbsolutePath(), null, 800.0f, 800.0f, true);
                                } else {
                                    v18.f(i).a(this, v18.a2);
                                    v18.f(i).a(this, v18.b2);
                                    this.w = kj4.s(null, x.location);
                                    imageReceiver.c0(qy5.i(x, moaVar.l.K), null, null, "jpg", null, 1);
                                }
                            }
                            H = null;
                        } else if (t07Var.C != null) {
                            File file = new File(kj4.A(4), Utilities.a(moaVar.l.C) + "." + py5.x(moaVar.l.C, "jpg"));
                            this.I = file.getAbsolutePath();
                            if (file.exists() && file.length() != 0) {
                                H = py5.H(file.getAbsolutePath(), null, 800.0f, 800.0f, true);
                            } else {
                                this.w = moaVar.l.C;
                                v18.f(i).a(this, v18.T1);
                                v18.f(i).a(this, v18.U1);
                                imageReceiver.d0(moaVar.l.C, null, null, "jpg", 1L);
                            }
                        }
                    }
                    z2 = z;
                    ug7Var = null;
                    r(z2, bitmap, ug7Var);
                }
                ug7Var = null;
                bitmap = H;
            }
            z2 = z;
            r(z2, bitmap, ug7Var);
        }
    }

    public final boolean f(Dialog dialog) {
        d42 d42Var = this.c;
        if (d42Var == null || dialog != d42Var) {
            return false;
        }
        d42Var.s1.q0(false);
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
                    PhotoViewer.q0().T1(null, this.a, null);
                    o(this.f, null, cm.O0(this.f), false);
                    cm.e(this.f);
                    this.f = null;
                    return;
                } else if (i == 14) {
                    if (intent != null && intent.getData() != null) {
                        cm.f3(new dg5(this, intent.getData(), (byte) 20));
                        return;
                    }
                    return;
                } else if (i == 15) {
                    p(this.f, null, true);
                    cm.e(this.f);
                    this.f = null;
                    return;
                } else {
                    return;
                }
            }
            d();
            d42 d42Var = this.c;
            if (d42Var != null) {
                d42Var.s1.F0(i, intent, this.f);
            }
            this.f = null;
        }
    }

    public final void i() {
        d42 d42Var = this.c;
        if (d42Var != null) {
            d42Var.F0();
        }
    }

    public final void j(int i, String[] strArr, int[] iArr) {
        d42 d42Var = this.c;
        if (d42Var != null) {
            if (i == 17) {
                d42Var.s1.k0(false);
                this.c.s1.o0();
            } else if (i == 4) {
                d42Var.s1.o0();
            }
        }
    }

    public final void k() {
        d42 d42Var = this.c;
        if (d42Var != null) {
            d42Var.G0();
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
                File r0 = cm.r0(null, false);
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
                pj4.g(e, true);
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
        fn8 fn8Var = new fn8(i, false, false, null);
        fn8Var.I = this.N;
        fn8Var.b0 = new br4(this, (byte) 8);
        this.a.presentFragment(fn8Var);
    }

    public final void n(boolean z, Runnable runnable, DialogInterface.OnDismissListener onDismissListener, int i) {
        dz0 dz0Var;
        e eVar = this.a;
        if (eVar != null && eVar.getParentActivity() != null) {
            this.X = false;
            this.Y = i;
            boolean z2 = this.K;
            e eVar2 = this.a;
            if (z2) {
                if (eVar2 != null && eVar2.getParentActivity() != null) {
                    d();
                    d42 d42Var = this.c;
                    d42Var.b3 = this.L;
                    d42Var.X0(1, false);
                    this.c.s1.getClass();
                    ChatAttachAlertPhotoLayout.D0();
                    this.c.u0();
                    d42 d42Var2 = this.c;
                    d42Var2.U = onDismissListener;
                    byte b = this.Y;
                    if (b != 0) {
                        d42Var2.U0 = new dz5(b, this.P);
                    }
                    this.a.showDialog(d42Var2);
                    return;
                }
                return;
            }
            jz0 i2 = wz8.i(eVar2.getParentActivity(), false, 1, null);
            if (i == 1) {
                i2.R = on6.a0("SetPhotoFor", null, 2131745116, this.P.first_name);
                i2.S = true;
            } else if (i == 2) {
                i2.R = on6.a0("SuggestPhotoFor", null, 2131743926, this.P.first_name);
                i2.S = true;
            } else {
                i2.R = on6.M0(2131752082, null);
                i2.S = true;
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            y40.t(null, 2131752072, arrayList, 2131232100, arrayList2);
            arrayList3.add(0);
            if (this.U) {
                y40.t(null, 2131752079, arrayList, 2131232432, arrayList2);
                arrayList3.add(4);
            }
            y40.t(null, 2131752087, arrayList, 2131232306, arrayList2);
            arrayList3.add(1);
            if (this.N) {
                y40.t(null, 2131752085, arrayList, 2131232368, arrayList2);
                arrayList3.add(2);
            }
            if (z) {
                y40.t(null, 2131751473, arrayList, 2131232122, arrayList2);
                arrayList3.add(3);
            }
            int[] iArr = new int[arrayList2.size()];
            int size = arrayList2.size();
            for (int i3 = 0; i3 < size; i3++) {
                iArr[i3] = ((Integer) arrayList2.get(i3)).intValue();
            }
            az5 az5Var = new az5(this, arrayList3, runnable, (byte) 0);
            i2.O = (CharSequence[]) arrayList.toArray(new CharSequence[0]);
            i2.P = iArr;
            i2.N = az5Var;
            i2.J0 = onDismissListener;
            this.a.showDialog(i2);
            if (z) {
                int i4 = j6c.k7;
                int v0 = j6c.v0(null, i4, false);
                int i5 = j6c.j7;
                i2.r0(arrayList.size() - 1, v0, j6c.v0(null, i5, false));
                int size2 = arrayList.size() - 1;
                if (size2 >= 0 && size2 < i2.y0.size() && (dz0Var = (dz0) i2.y0.get(size2)) != null && dz0Var.getTextView() != null && dz0Var.getImageView() != null) {
                    m7c.X(dz0Var.getTextView(), i4, null);
                    m7c.s(dz0Var.getImageView(), i5, null, PorterDuff.Mode.MULTIPLY);
                }
            }
        }
    }

    public final void o(String str, String str2, Pair pair, boolean z) {
        ArrayList arrayList = new ArrayList();
        p07 p07Var = new p07(0, str, ((Integer) pair.first).intValue(), false, 0, 0);
        p07Var.m(pair);
        p07Var.b = z;
        p07Var.c = str2;
        arrayList.add(p07Var);
        PhotoViewer.q0().T1(null, this.a, null);
        PhotoViewer.q0().o1(arrayList, 0, 1, false, new cz5(this, arrayList), null);
        PhotoViewer.q0().T = true;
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
        so8 so8Var = new so8(0, null, hashMap, arrayList, 1, false, null, this.V);
        ?? obj = new Object();
        obj.d = this;
        obj.b = hashMap;
        obj.c = arrayList;
        so8Var.w0 = obj;
        so8Var.r0(1, false);
        so8Var.t0 = this.b.getInitialSearchString();
        boolean z = this.W;
        e eVar = this.a;
        if (z) {
            eVar.showAsSheet(so8Var);
        } else {
            eVar.presentFragment(so8Var);
        }
    }

    public final void r(boolean z, Bitmap bitmap, ug7 ug7Var) {
        TLRPC.VideoSize videoSize;
        if (bitmap != null) {
            this.R = null;
            this.Q = null;
            this.H = null;
            this.y = null;
            if (ug7Var == null) {
                videoSize = null;
            } else {
                videoSize = ug7Var.s;
            }
            this.S = videoSize;
            this.h = py5.U(bitmap, 800.0f, 800.0f, 80, 320, 320);
            TLRPC.PhotoSize U = py5.U(bitmap, 150.0f, 150.0f, 80, 150, 150);
            this.n = U;
            if (U != null) {
                try {
                    kj4.H(this.d);
                    Bitmap decodeFile = BitmapFactory.decodeFile(kj4.L(this.n, null, true, true).getAbsolutePath());
                    this.r = decodeFile;
                    py5.z().L(new BitmapDrawable(decodeFile), this.n.location.volume_id + "_" + this.n.location.local_id + "@50_50", true);
                } catch (Throwable unused) {
                }
            }
            bitmap.recycle();
            if (this.h != null) {
                ztc.h(this.d).u(false);
                StringBuilder sb = new StringBuilder();
                sb.append(kj4.A(4));
                sb.append("/");
                sb.append(this.h.location.volume_id);
                sb.append("_");
                this.w = cyb.h(sb, this.h.location.local_id, ".jpg");
                if (this.O) {
                    if (ug7Var != null && ug7Var.r0 != null) {
                        if (this.M && !ep7.s1(this.d).q4.N0.f) {
                            ez5 ez5Var = this.b;
                            if (ez5Var != null) {
                                ez5Var.U(z, true);
                            }
                            ez5 ez5Var2 = this.b;
                            if (ez5Var2 != null) {
                                ez5Var2.b0(null, null, 0.0d, null, this.h, this.n, this.s, null);
                                this.b.b0(null, null, this.T, this.y, this.h, this.n, this.s, this.S);
                                b();
                                return;
                            }
                            return;
                        }
                        this.H = ug7Var;
                        byc bycVar = ug7Var.r0;
                        long j = bycVar.a;
                        if (j < 0) {
                            j = 0;
                        }
                        this.T = (bycVar.c - j) / 1000000.0d;
                        bycVar.Z = false;
                        v18.f(this.d).a(this, v18.c2);
                        v18.f(this.d).a(this, v18.e2);
                        v18.f(this.d).a(this, v18.d2);
                        MediaController.x().e0(ug7Var, true, true, false);
                        this.w = null;
                        ez5 ez5Var3 = this.b;
                        if (ez5Var3 != null) {
                            ez5Var3.U(z, true);
                        }
                        this.s = true;
                    } else {
                        ez5 ez5Var4 = this.b;
                        if (ez5Var4 != null) {
                            ez5Var4.U(z, false);
                        }
                        this.s = false;
                    }
                    v18.f(this.d).a(this, v18.W1);
                    v18.f(this.d).a(this, v18.Y1);
                    v18.f(this.d).a(this, v18.X1);
                    if (this.w != null) {
                        kj4.H(this.d).j0(false, 16777216, this.w, true);
                    }
                }
                ez5 ez5Var5 = this.b;
                if (ez5Var5 != null) {
                    ez5Var5.b0(null, null, 0.0d, null, this.h, this.n, this.s, null);
                }
            }
        }
    }

    public final void s(p07 p07Var) {
        Bitmap H;
        String str = p07Var.h;
        if (str == null) {
            str = p07Var.I;
        }
        ug7 ug7Var = null;
        if ((p07Var.b || p07Var.s != null) && !p07Var.d()) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.id = 0;
            tL_message.message = "";
            tL_message.media = new TLRPC.TL_messageMediaEmpty();
            tL_message.action = new TLRPC.TL_messageActionEmpty();
            tL_message.dialog_id = 0L;
            ug7 ug7Var2 = new ug7(ztc.w0, tL_message, false, false);
            TLRPC.Message message = ug7Var2.k;
            File A = kj4.A(4);
            message.attachPath = new File(A, hwa.p() + "_avatar.mp4").getAbsolutePath();
            ug7Var2.r0 = p07Var.s;
            ug7Var2.s = p07Var.S;
            H = py5.H(p07Var.c, null, 800.0f, 800.0f, true);
            ug7Var = ug7Var2;
        } else {
            H = py5.H(str, null, 800.0f, 800.0f, true);
        }
        r(false, H, ug7Var);
    }
}
