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
public final class bs5 implements nt7 {
    public e97 E;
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
    public as5 b;
    public w22 c;
    public String f;
    public TLRPC.PhotoSize h;
    public TLRPC.PhotoSize n;
    public Bitmap r;
    public boolean s;
    public String w;
    public String x;
    public String y;
    public final int d = nic.t0;
    public boolean H = true;
    public boolean K = true;
    public boolean L = true;
    public final ImageReceiver e = new ImageReceiver(null);

    public bs5(int i, boolean z, boolean z2) {
        this.R = z;
        this.J = z2;
        this.W = i;
    }

    public final void a() {
        this.U = true;
        String str = this.w;
        int i = this.d;
        if (str != null) {
            ze4.H(i).b(this.w, false);
        }
        if (this.x != null) {
            ze4.H(i).b(this.x, false);
        }
        as5 as5Var = this.b;
        if (as5Var != null) {
            as5Var.U();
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
        wg0 wg0Var;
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
                as5 as5Var = this.b;
                if (as5Var != null && as5Var.x()) {
                    as5 as5Var2 = this.b;
                    Objects.requireNonNull(as5Var2);
                    wg0Var = new wg0(as5Var2, (byte) 3);
                } else {
                    wg0Var = null;
                }
                w22Var2.Z1 = b;
                w22Var2.a2 = wg0Var;
                w22Var2.b2 = false;
                k22 k22Var = w22Var2.H1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = w22Var2.p1;
                if (k22Var == null || k22Var == chatAttachAlertPhotoLayout) {
                    w22Var2.B2.setVisibility(8);
                }
                byte b2 = w22Var2.Z1;
                dy0 dy0Var = w22Var2.v2;
                if (b2 == 2) {
                    dy0Var.setText(ag6.M0(2131752078, null));
                } else {
                    dy0Var.setText(ag6.M0(2131752080, null));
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
                w22Var.d3 = new xr5(this);
                w22Var.V0 = this;
            }
            dy0 dy0Var2 = w22Var.v2;
            byte b3 = this.V;
            if (b3 == 1) {
                dy0Var2.setText(ag6.a0("SetPhotoFor", null, 2131745190, this.M.first_name));
            } else if (b3 == 2) {
                dy0Var2.setText(ag6.a0("SuggestPhotoFor", null, 2131744000, this.M.first_name));
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        as5 as5Var;
        e eVar;
        String str;
        int i3 = rt7.Y1;
        int i4 = rt7.X1;
        int i5 = this.d;
        int i6 = rt7.W1;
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
                    as5 as5Var2 = this.b;
                    this.X = min;
                    as5Var2.I(min);
                    return;
                }
                return;
            }
            int i7 = rt7.U1;
            int i8 = rt7.T1;
            int i9 = rt7.b2;
            int i10 = rt7.a2;
            if (i != i10 && i != i9 && i != i8 && i != i7) {
                int i11 = rt7.e2;
                int i12 = rt7.d2;
                int i13 = rt7.c2;
                if (i == i11) {
                    if (((e97) objArr[0]) == this.E && this.a != null) {
                        rt7.f(i5).n(this, i13);
                        rt7.f(i5).n(this, i11);
                        rt7.f(i5).n(this, i12);
                        b();
                        return;
                    }
                    return;
                } else if (i == i12) {
                    if (((e97) objArr[0]) == this.E && this.a != null) {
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
                            Bitmap r = kea.r(str3, (long) (longValue3 * 1000.0d), null, true);
                            if (r != null) {
                                ze4.H(i5);
                                File L = ze4.L(this.n, null, true, true);
                                if (L != null) {
                                    if (e21.a) {
                                        ef4.d("delete file " + L);
                                    }
                                    L.delete();
                                }
                                ze4.H(i5);
                                File L2 = ze4.L(this.h, null, true, true);
                                if (L2 != null) {
                                    if (e21.a) {
                                        ef4.d("delete file " + L2);
                                    }
                                    L2.delete();
                                }
                                this.h = kr5.U(r, 800.0f, 800.0f, 80, 320, 320);
                                TLRPC.PhotoSize U = kr5.U(r, 150.0f, 150.0f, 80, 150, 150);
                                this.n = U;
                                if (U != null) {
                                    try {
                                        ze4.H(i5);
                                        Bitmap decodeFile = BitmapFactory.decodeFile(ze4.L(this.n, null, true, true).getAbsolutePath());
                                        kr5.z().L(new BitmapDrawable(decodeFile), this.n.location.volume_id + "_" + this.n.location.local_id + "@50_50", true);
                                    } catch (Throwable unused) {
                                    }
                                }
                            }
                            rt7.f(i5).n(this, i13);
                            rt7.f(i5).n(this, i11);
                            rt7.f(i5).n(this, i12);
                            this.y = str3;
                            this.x = str3;
                            this.E = null;
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == i13 && ((e97) objArr[0]) == this.E && (eVar = this.a) != null) {
                    this.x = (String) objArr[1];
                    eVar.getFileLoader().i0(this.x, false, false, (int) this.E.r0.q, 33554432, false);
                    return;
                } else {
                    return;
                }
            }
            this.X = 1.0f;
            if (((String) objArr[0]).equals(this.w)) {
                rt7.f(i5).n(this, i10);
                rt7.f(i5).n(this, i9);
                rt7.f(i5).n(this, i8);
                rt7.f(i5).n(this, i7);
                this.w = null;
                if (i != i10 && i != i8) {
                    this.e.g0(null);
                    as5 as5Var3 = this.b;
                    if (as5Var3 != null) {
                        as5Var3.U();
                        return;
                    }
                    return;
                }
                r(false, kr5.H(this.F, null, 800.0f, 800.0f, true), null);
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
            rt7.f(i5).n(this, i6);
            rt7.f(i5).n(this, i3);
            rt7.f(i5).n(this, i4);
            if (i == i6 && (as5Var = this.b) != null) {
                as5Var.V(this.N, this.O, this.Q, this.y, this.h, this.n, this.s, this.P);
            }
            b();
        }
    }

    public final void e(ArrayList arrayList, boolean z) {
        e97 e97Var;
        boolean z2;
        Bitmap H;
        if (!arrayList.isEmpty()) {
            jea jeaVar = (jea) arrayList.get(0);
            Bitmap bitmap = null;
            if ((jeaVar.o || jeaVar.k != null) && !jeaVar.p) {
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.id = 0;
                tL_message.message = "";
                tL_message.media = new TLRPC.TL_messageMediaEmpty();
                tL_message.action = new TLRPC.TL_messageActionEmpty();
                tL_message.dialog_id = 0L;
                e97Var = new e97(nic.t0, tL_message, false, false);
                e97Var.k.attachPath = new File(ze4.A(4), tla.p() + "_avatar.mp4").getAbsolutePath();
                e97Var.r0 = jeaVar.k;
                e97Var.s = jeaVar.v;
                bitmap = kr5.H(jeaVar.e, null, 800.0f, 800.0f, true);
            } else {
                String str = jeaVar.c;
                if (str != null) {
                    H = kr5.H(str, null, 800.0f, 800.0f, true);
                } else {
                    at6 at6Var = jeaVar.l;
                    if (at6Var != null) {
                        TLRPC.Photo photo = at6Var.K;
                        ImageReceiver imageReceiver = this.e;
                        int i = this.d;
                        if (photo != null) {
                            TLRPC.PhotoSize x = ze4.x(photo.sizes, pl.Z0(false), false, null, false);
                            if (x != null) {
                                ze4.H(i);
                                File L = ze4.L(x, null, true, true);
                                this.F = L.getAbsolutePath();
                                if (!L.exists()) {
                                    ze4.H(i);
                                    L = ze4.L(x, null, false, true);
                                    if (!L.exists()) {
                                        L = null;
                                    }
                                }
                                if (L != null) {
                                    H = kr5.H(L.getAbsolutePath(), null, 800.0f, 800.0f, true);
                                } else {
                                    rt7.f(i).a(this, rt7.a2);
                                    rt7.f(i).a(this, rt7.b2);
                                    this.w = ze4.s(null, x.location);
                                    imageReceiver.d0(lr5.i(x, jeaVar.l.K), null, null, "jpg", null, 1);
                                }
                            }
                            H = null;
                        } else if (at6Var.C != null) {
                            File file = new File(ze4.A(4), Utilities.a(jeaVar.l.C) + "." + kr5.x(jeaVar.l.C, "jpg"));
                            this.F = file.getAbsolutePath();
                            if (file.exists() && file.length() != 0) {
                                H = kr5.H(file.getAbsolutePath(), null, 800.0f, 800.0f, true);
                            } else {
                                this.w = jeaVar.l.C;
                                rt7.f(i).a(this, rt7.T1);
                                rt7.f(i).a(this, rt7.U1);
                                imageReceiver.e0(jeaVar.l.C, null, null, "jpg", 1L);
                            }
                        }
                    }
                    z2 = z;
                    e97Var = null;
                    r(z2, bitmap, e97Var);
                }
                e97Var = null;
                bitmap = H;
            }
            z2 = z;
            r(z2, bitmap, e97Var);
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
                    o(this.f, null, pl.O0(this.f), false);
                    pl.e(this.f);
                    this.f = null;
                    return;
                } else if (i == 14) {
                    if (intent != null && intent.getData() != null) {
                        pl.e3(new oh5(this, intent.getData(), (byte) 11));
                        return;
                    }
                    return;
                } else if (i == 15) {
                    p(this.f, null, true);
                    pl.e(this.f);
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
                File r0 = pl.r0(null, false);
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
                ef4.g(e, true);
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
        ee8 ee8Var = new ee8(i, false, false, null);
        ee8Var.F = this.K;
        ee8Var.Y = new or3(this);
        this.a.presentFragment(ee8Var);
    }

    public final void n(boolean z, Runnable runnable, DialogInterface.OnDismissListener onDismissListener, int i) {
        fy0 fy0Var;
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
                        w22Var2.R0 = new zr5(b, this.M);
                    }
                    this.a.showDialog(w22Var2);
                    return;
                }
                return;
            }
            ly0 i2 = xq8.i(eVar2.getParentActivity(), false, 1, null);
            if (i == 1) {
                i2.O = ag6.a0("SetPhotoFor", null, 2131745190, this.M.first_name);
                i2.P = true;
            } else if (i == 2) {
                i2.O = ag6.a0("SuggestPhotoFor", null, 2131744000, this.M.first_name);
                i2.P = true;
            } else {
                i2.O = ag6.M0(2131752080, null);
                i2.P = true;
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            a10.s(null, 2131752070, arrayList, 2131232094, arrayList2);
            arrayList3.add(0);
            if (this.R) {
                a10.s(null, 2131752077, arrayList, 2131232426, arrayList2);
                arrayList3.add(4);
            }
            a10.s(null, 2131752085, arrayList, 2131232300, arrayList2);
            arrayList3.add(1);
            if (this.K) {
                a10.s(null, 2131752083, arrayList, 2131232362, arrayList2);
                arrayList3.add(2);
            }
            if (z) {
                a10.s(null, 2131751471, arrayList, 2131232116, arrayList2);
                arrayList3.add(3);
            }
            int[] iArr = new int[arrayList2.size()];
            int size = arrayList2.size();
            for (int i3 = 0; i3 < size; i3++) {
                iArr[i3] = ((Integer) arrayList2.get(i3)).intValue();
            }
            wr5 wr5Var = new wr5(this, arrayList3, runnable, (byte) 0);
            i2.L = (CharSequence[]) arrayList.toArray(new CharSequence[0]);
            i2.M = iArr;
            i2.K = wr5Var;
            i2.G0 = onDismissListener;
            this.a.showDialog(i2);
            if (z) {
                int i4 = lvb.q7;
                int w0 = lvb.w0(null, i4, false);
                int i5 = lvb.p7;
                i2.s0(arrayList.size() - 1, w0, lvb.w0(null, i5, false));
                int size2 = arrayList.size() - 1;
                if (size2 >= 0 && size2 < i2.v0.size() && (fy0Var = (fy0) i2.v0.get(size2)) != null && fy0Var.getTextView() != null && fy0Var.getImageView() != null) {
                    jwb.X(fy0Var.getTextView(), i4, null);
                    jwb.s(fy0Var.getImageView(), i5, null, PorterDuff.Mode.MULTIPLY);
                }
            }
        }
    }

    public final void o(String str, String str2, Pair pair, boolean z) {
        ArrayList arrayList = new ArrayList();
        ws6 ws6Var = new ws6(0, str, ((Integer) pair.first).intValue(), false, 0, 0);
        ws6Var.m(pair);
        ws6Var.b = z;
        ws6Var.c = str2;
        arrayList.add(ws6Var);
        PhotoViewer.r0().T1(null, this.a, null);
        PhotoViewer.r0().o1(arrayList, 0, 1, false, new yr5(this, arrayList), null);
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
        sf8 sf8Var = new sf8(0, null, hashMap, arrayList, 1, false, null, this.S);
        ?? obj = new Object();
        obj.d = this;
        obj.b = hashMap;
        obj.c = arrayList;
        sf8Var.t0 = obj;
        sf8Var.k0(1, false);
        sf8Var.q0 = this.b.getInitialSearchString();
        boolean z = this.T;
        e eVar = this.a;
        if (z) {
            eVar.showAsSheet(sf8Var);
        } else {
            eVar.presentFragment(sf8Var);
        }
    }

    public final void r(boolean z, Bitmap bitmap, e97 e97Var) {
        TLRPC.VideoSize videoSize;
        if (bitmap != null) {
            this.O = null;
            this.N = null;
            this.E = null;
            this.y = null;
            if (e97Var == null) {
                videoSize = null;
            } else {
                videoSize = e97Var.s;
            }
            this.P = videoSize;
            this.h = kr5.U(bitmap, 800.0f, 800.0f, 80, 320, 320);
            TLRPC.PhotoSize U = kr5.U(bitmap, 150.0f, 150.0f, 80, 150, 150);
            this.n = U;
            if (U != null) {
                try {
                    ze4.H(this.d);
                    Bitmap decodeFile = BitmapFactory.decodeFile(ze4.L(this.n, null, true, true).getAbsolutePath());
                    this.r = decodeFile;
                    kr5.z().L(new BitmapDrawable(decodeFile), this.n.location.volume_id + "_" + this.n.location.local_id + "@50_50", true);
                } catch (Throwable unused) {
                }
            }
            bitmap.recycle();
            if (this.h != null) {
                nic.h(this.d).u(false);
                StringBuilder sb = new StringBuilder();
                sb.append(ze4.A(4));
                sb.append("/");
                sb.append(this.h.location.volume_id);
                sb.append("_");
                this.w = io9.k(sb, this.h.location.local_id, ".jpg");
                if (this.L) {
                    if (e97Var != null && e97Var.r0 != null) {
                        if (this.J && !kh7.s1(this.d).n4.O0.f) {
                            as5 as5Var = this.b;
                            if (as5Var != null) {
                                as5Var.P(z, true);
                            }
                            as5 as5Var2 = this.b;
                            if (as5Var2 != null) {
                                as5Var2.V(null, null, 0.0d, null, this.h, this.n, this.s, null);
                                this.b.V(null, null, this.Q, this.y, this.h, this.n, this.s, this.P);
                                b();
                                return;
                            }
                            return;
                        }
                        this.E = e97Var;
                        emc emcVar = e97Var.r0;
                        long j = emcVar.a;
                        if (j < 0) {
                            j = 0;
                        }
                        this.Q = (emcVar.c - j) / 1000000.0d;
                        emcVar.Y = false;
                        rt7.f(this.d).a(this, rt7.c2);
                        rt7.f(this.d).a(this, rt7.e2);
                        rt7.f(this.d).a(this, rt7.d2);
                        MediaController.z().j0(e97Var, true, true, false);
                        this.w = null;
                        as5 as5Var3 = this.b;
                        if (as5Var3 != null) {
                            as5Var3.P(z, true);
                        }
                        this.s = true;
                    } else {
                        as5 as5Var4 = this.b;
                        if (as5Var4 != null) {
                            as5Var4.P(z, false);
                        }
                        this.s = false;
                    }
                    rt7.f(this.d).a(this, rt7.W1);
                    rt7.f(this.d).a(this, rt7.Y1);
                    rt7.f(this.d).a(this, rt7.X1);
                    if (this.w != null) {
                        ze4.H(this.d).j0(false, 16777216, this.w, true);
                    }
                }
                as5 as5Var5 = this.b;
                if (as5Var5 != null) {
                    as5Var5.V(null, null, 0.0d, null, this.h, this.n, this.s, null);
                }
            }
        }
    }

    public final void s(ws6 ws6Var) {
        Bitmap H;
        String str = ws6Var.h;
        if (str == null) {
            str = ws6Var.I;
        }
        e97 e97Var = null;
        if ((ws6Var.b || ws6Var.s != null) && !ws6Var.d()) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.id = 0;
            tL_message.message = "";
            tL_message.media = new TLRPC.TL_messageMediaEmpty();
            tL_message.action = new TLRPC.TL_messageActionEmpty();
            tL_message.dialog_id = 0L;
            e97 e97Var2 = new e97(nic.t0, tL_message, false, false);
            TLRPC.Message message = e97Var2.k;
            File A = ze4.A(4);
            message.attachPath = new File(A, tla.p() + "_avatar.mp4").getAbsolutePath();
            e97Var2.r0 = ws6Var.s;
            e97Var2.s = ws6Var.S;
            H = kr5.H(ws6Var.c, null, 800.0f, 800.0f, true);
            e97Var = e97Var2;
        } else {
            H = kr5.H(str, null, 800.0f, 800.0f, true);
        }
        r(false, H, e97Var);
    }
}
