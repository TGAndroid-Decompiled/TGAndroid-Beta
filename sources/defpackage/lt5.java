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
public final class lt5 implements nu7 {
    public ca7 E;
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
    public kt5 b;
    public b32 c;
    public String f;
    public TLRPC.PhotoSize h;
    public TLRPC.PhotoSize n;
    public Bitmap r;
    public boolean s;
    public String w;
    public String x;
    public String y;
    public final int d = djc.t0;
    public boolean H = true;
    public boolean K = true;
    public boolean L = true;
    public final ImageReceiver e = new ImageReceiver(null);

    public lt5(int i, boolean z, boolean z2) {
        this.R = z;
        this.J = z2;
        this.W = i;
    }

    public final void a() {
        this.U = true;
        String str = this.w;
        int i = this.d;
        if (str != null) {
            gf4.H(i).b(this.w, false);
        }
        if (this.x != null) {
            gf4.H(i).b(this.x, false);
        }
        kt5 kt5Var = this.b;
        if (kt5Var != null) {
            kt5Var.U();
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
        b32 b32Var = this.c;
        if (b32Var != null) {
            b32Var.d();
            this.c.C0();
        }
    }

    public final void d() {
        byte b;
        gh0 gh0Var;
        boolean z;
        e eVar = this.a;
        if (eVar != null && eVar.getParentActivity() != null) {
            b32 b32Var = this.c;
            if (b32Var == null) {
                b32 b32Var2 = new b32(this.a.getParentActivity(), this.a, this.S, this.T);
                this.c = b32Var2;
                if (this.R) {
                    b = 2;
                } else {
                    b = 1;
                }
                kt5 kt5Var = this.b;
                if (kt5Var != null && kt5Var.y()) {
                    kt5 kt5Var2 = this.b;
                    Objects.requireNonNull(kt5Var2);
                    gh0Var = new gh0(kt5Var2, (byte) 3);
                } else {
                    gh0Var = null;
                }
                b32Var2.Z1 = b;
                b32Var2.a2 = gh0Var;
                b32Var2.b2 = false;
                p22 p22Var = b32Var2.H1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = b32Var2.p1;
                if (p22Var == null || p22Var == chatAttachAlertPhotoLayout) {
                    b32Var2.B2.setVisibility(8);
                }
                byte b2 = b32Var2.Z1;
                ny0 ny0Var = b32Var2.v2;
                if (b2 == 2) {
                    ny0Var.setText(jh6.M0(2131752080, null));
                } else {
                    ny0Var.setText(jh6.M0(2131752082, null));
                }
                if (chatAttachAlertPhotoLayout != null) {
                    b32 b32Var3 = chatAttachAlertPhotoLayout.d;
                    if (b32Var3.Z1 != 0 && !b32Var3.G0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    chatAttachAlertPhotoLayout.v1 = z;
                }
                b32Var = this.c;
                b32Var.d3 = new ht5(this);
                b32Var.V0 = this;
            }
            ny0 ny0Var2 = b32Var.v2;
            byte b3 = this.V;
            if (b3 == 1) {
                ny0Var2.setText(jh6.a0("SetPhotoFor", null, 2131745168, this.M.first_name));
            } else if (b3 == 2) {
                ny0Var2.setText(jh6.a0("SuggestPhotoFor", null, 2131743978, this.M.first_name));
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        kt5 kt5Var;
        e eVar;
        String str;
        int i3 = ru7.Y1;
        int i4 = ru7.X1;
        int i5 = this.d;
        int i6 = ru7.W1;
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
                    kt5 kt5Var2 = this.b;
                    this.X = min;
                    kt5Var2.J(min);
                    return;
                }
                return;
            }
            int i7 = ru7.U1;
            int i8 = ru7.T1;
            int i9 = ru7.b2;
            int i10 = ru7.a2;
            if (i != i10 && i != i9 && i != i8 && i != i7) {
                int i11 = ru7.e2;
                int i12 = ru7.d2;
                int i13 = ru7.c2;
                if (i == i11) {
                    if (((ca7) objArr[0]) == this.E && this.a != null) {
                        ru7.f(i5).n(this, i13);
                        ru7.f(i5).n(this, i11);
                        ru7.f(i5).n(this, i12);
                        b();
                        return;
                    }
                    return;
                } else if (i == i12) {
                    if (((ca7) objArr[0]) == this.E && this.a != null) {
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
                            Bitmap r = ifa.r(str3, (long) (longValue3 * 1000.0d), null, true);
                            if (r != null) {
                                gf4.H(i5);
                                File L = gf4.L(this.n, null, true, true);
                                if (L != null) {
                                    if (o21.a) {
                                        lf4.d("delete file " + L);
                                    }
                                    L.delete();
                                }
                                gf4.H(i5);
                                File L2 = gf4.L(this.h, null, true, true);
                                if (L2 != null) {
                                    if (o21.a) {
                                        lf4.d("delete file " + L2);
                                    }
                                    L2.delete();
                                }
                                this.h = us5.U(r, 800.0f, 800.0f, 80, 320, 320);
                                TLRPC.PhotoSize U = us5.U(r, 150.0f, 150.0f, 80, 150, 150);
                                this.n = U;
                                if (U != null) {
                                    try {
                                        gf4.H(i5);
                                        Bitmap decodeFile = BitmapFactory.decodeFile(gf4.L(this.n, null, true, true).getAbsolutePath());
                                        us5.z().L(new BitmapDrawable(decodeFile), this.n.location.volume_id + "_" + this.n.location.local_id + "@50_50", true);
                                    } catch (Throwable unused) {
                                    }
                                }
                            }
                            ru7.f(i5).n(this, i13);
                            ru7.f(i5).n(this, i11);
                            ru7.f(i5).n(this, i12);
                            this.y = str3;
                            this.x = str3;
                            this.E = null;
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == i13 && ((ca7) objArr[0]) == this.E && (eVar = this.a) != null) {
                    this.x = (String) objArr[1];
                    eVar.getFileLoader().i0(this.x, false, false, (int) this.E.r0.q, 33554432, false);
                    return;
                } else {
                    return;
                }
            }
            this.X = 1.0f;
            if (((String) objArr[0]).equals(this.w)) {
                ru7.f(i5).n(this, i10);
                ru7.f(i5).n(this, i9);
                ru7.f(i5).n(this, i8);
                ru7.f(i5).n(this, i7);
                this.w = null;
                if (i != i10 && i != i8) {
                    this.e.g0(null);
                    kt5 kt5Var3 = this.b;
                    if (kt5Var3 != null) {
                        kt5Var3.U();
                        return;
                    }
                    return;
                }
                r(false, us5.H(this.F, null, 800.0f, 800.0f, true), null);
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
            ru7.f(i5).n(this, i6);
            ru7.f(i5).n(this, i3);
            ru7.f(i5).n(this, i4);
            if (i == i6 && (kt5Var = this.b) != null) {
                kt5Var.V(this.N, this.O, this.Q, this.y, this.h, this.n, this.s, this.P);
            }
            b();
        }
    }

    public final void e(ArrayList arrayList, boolean z) {
        ca7 ca7Var;
        boolean z2;
        Bitmap H;
        if (!arrayList.isEmpty()) {
            hfa hfaVar = (hfa) arrayList.get(0);
            Bitmap bitmap = null;
            if ((hfaVar.o || hfaVar.k != null) && !hfaVar.p) {
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.id = 0;
                tL_message.message = "";
                tL_message.media = new TLRPC.TL_messageMediaEmpty();
                tL_message.action = new TLRPC.TL_messageActionEmpty();
                tL_message.dialog_id = 0L;
                ca7Var = new ca7(djc.t0, tL_message, false, false);
                ca7Var.k.attachPath = new File(gf4.A(4), uma.p() + "_avatar.mp4").getAbsolutePath();
                ca7Var.r0 = hfaVar.k;
                ca7Var.s = hfaVar.v;
                bitmap = us5.H(hfaVar.e, null, 800.0f, 800.0f, true);
            } else {
                String str = hfaVar.c;
                if (str != null) {
                    H = us5.H(str, null, 800.0f, 800.0f, true);
                } else {
                    zt6 zt6Var = hfaVar.l;
                    if (zt6Var != null) {
                        TLRPC.Photo photo = zt6Var.K;
                        ImageReceiver imageReceiver = this.e;
                        int i = this.d;
                        if (photo != null) {
                            TLRPC.PhotoSize x = gf4.x(photo.sizes, am.a1(false), false, null, false);
                            if (x != null) {
                                gf4.H(i);
                                File L = gf4.L(x, null, true, true);
                                this.F = L.getAbsolutePath();
                                if (!L.exists()) {
                                    gf4.H(i);
                                    L = gf4.L(x, null, false, true);
                                    if (!L.exists()) {
                                        L = null;
                                    }
                                }
                                if (L != null) {
                                    H = us5.H(L.getAbsolutePath(), null, 800.0f, 800.0f, true);
                                } else {
                                    ru7.f(i).a(this, ru7.a2);
                                    ru7.f(i).a(this, ru7.b2);
                                    this.w = gf4.s(null, x.location);
                                    imageReceiver.d0(vs5.i(x, hfaVar.l.K), null, null, "jpg", null, 1);
                                }
                            }
                            H = null;
                        } else if (zt6Var.C != null) {
                            File file = new File(gf4.A(4), Utilities.a(hfaVar.l.C) + "." + us5.x(hfaVar.l.C, "jpg"));
                            this.F = file.getAbsolutePath();
                            if (file.exists() && file.length() != 0) {
                                H = us5.H(file.getAbsolutePath(), null, 800.0f, 800.0f, true);
                            } else {
                                this.w = hfaVar.l.C;
                                ru7.f(i).a(this, ru7.T1);
                                ru7.f(i).a(this, ru7.U1);
                                imageReceiver.e0(hfaVar.l.C, null, null, "jpg", 1L);
                            }
                        }
                    }
                    z2 = z;
                    ca7Var = null;
                    r(z2, bitmap, ca7Var);
                }
                ca7Var = null;
                bitmap = H;
            }
            z2 = z;
            r(z2, bitmap, ca7Var);
        }
    }

    public final boolean f(Dialog dialog) {
        b32 b32Var = this.c;
        if (b32Var == null || dialog != b32Var) {
            return false;
        }
        b32Var.p1.p0(false);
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
                    o(this.f, null, am.O0(this.f), false);
                    am.e(this.f);
                    this.f = null;
                    return;
                } else if (i == 14) {
                    if (intent != null && intent.getData() != null) {
                        am.f3(new ti5(this, intent.getData(), (byte) 14));
                        return;
                    }
                    return;
                } else if (i == 15) {
                    p(this.f, null, true);
                    am.e(this.f);
                    this.f = null;
                    return;
                } else {
                    return;
                }
            }
            d();
            b32 b32Var = this.c;
            if (b32Var != null) {
                b32Var.p1.z0(i, intent, this.f);
            }
            this.f = null;
        }
    }

    public final void i() {
        b32 b32Var = this.c;
        if (b32Var != null) {
            b32Var.F0();
        }
    }

    public final void j(int i, String[] strArr, int[] iArr) {
        b32 b32Var = this.c;
        if (b32Var != null) {
            if (i == 17) {
                b32Var.p1.j0(false);
                this.c.p1.n0();
            } else if (i == 4) {
                b32Var.p1.n0();
            }
        }
    }

    public final void k() {
        b32 b32Var = this.c;
        if (b32Var != null) {
            b32Var.G0();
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
                File r0 = am.r0(null, false);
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
                lf4.g(e, true);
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
        hf8 hf8Var = new hf8(i, false, false, null);
        hf8Var.F = this.K;
        hf8Var.Y = new w64(this, (byte) 12);
        this.a.presentFragment(hf8Var);
    }

    public final void n(boolean z, Runnable runnable, DialogInterface.OnDismissListener onDismissListener, int i) {
        py0 py0Var;
        e eVar = this.a;
        if (eVar != null && eVar.getParentActivity() != null) {
            this.U = false;
            this.V = i;
            boolean z2 = this.H;
            e eVar2 = this.a;
            if (z2) {
                if (eVar2 != null && eVar2.getParentActivity() != null) {
                    d();
                    b32 b32Var = this.c;
                    b32Var.Y2 = this.I;
                    b32Var.X0(1, false);
                    this.c.p1.getClass();
                    ChatAttachAlertPhotoLayout.x0();
                    this.c.v0();
                    b32 b32Var2 = this.c;
                    b32Var2.R = onDismissListener;
                    byte b = this.V;
                    if (b != 0) {
                        b32Var2.R0 = new jt5(b, this.M);
                    }
                    this.a.showDialog(b32Var2);
                    return;
                }
                return;
            }
            vy0 i2 = zr8.i(eVar2.getParentActivity(), false, 1, null);
            if (i == 1) {
                i2.O = jh6.a0("SetPhotoFor", null, 2131745168, this.M.first_name);
                i2.P = true;
            } else if (i == 2) {
                i2.O = jh6.a0("SuggestPhotoFor", null, 2131743978, this.M.first_name);
                i2.P = true;
            } else {
                i2.O = jh6.M0(2131752082, null);
                i2.P = true;
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            j10.s(null, 2131752072, arrayList, 2131232096, arrayList2);
            arrayList3.add(0);
            if (this.R) {
                j10.s(null, 2131752079, arrayList, 2131232428, arrayList2);
                arrayList3.add(4);
            }
            j10.s(null, 2131752087, arrayList, 2131232302, arrayList2);
            arrayList3.add(1);
            if (this.K) {
                j10.s(null, 2131752085, arrayList, 2131232364, arrayList2);
                arrayList3.add(2);
            }
            if (z) {
                j10.s(null, 2131751473, arrayList, 2131232118, arrayList2);
                arrayList3.add(3);
            }
            int[] iArr = new int[arrayList2.size()];
            int size = arrayList2.size();
            for (int i3 = 0; i3 < size; i3++) {
                iArr[i3] = ((Integer) arrayList2.get(i3)).intValue();
            }
            gt5 gt5Var = new gt5(this, arrayList3, runnable, (byte) 0);
            i2.L = (CharSequence[]) arrayList.toArray(new CharSequence[0]);
            i2.M = iArr;
            i2.K = gt5Var;
            i2.G0 = onDismissListener;
            this.a.showDialog(i2);
            if (z) {
                int i4 = jwb.q7;
                int x0 = jwb.x0(null, i4, false);
                int i5 = jwb.p7;
                i2.s0(arrayList.size() - 1, x0, jwb.x0(null, i5, false));
                int size2 = arrayList.size() - 1;
                if (size2 >= 0 && size2 < i2.v0.size() && (py0Var = (py0) i2.v0.get(size2)) != null && py0Var.getTextView() != null && py0Var.getImageView() != null) {
                    hxb.X(py0Var.getTextView(), i4, null);
                    hxb.s(py0Var.getImageView(), i5, null, PorterDuff.Mode.MULTIPLY);
                }
            }
        }
    }

    public final void o(String str, String str2, Pair pair, boolean z) {
        ArrayList arrayList = new ArrayList();
        vt6 vt6Var = new vt6(0, str, ((Integer) pair.first).intValue(), false, 0, 0);
        vt6Var.m(pair);
        vt6Var.b = z;
        vt6Var.c = str2;
        arrayList.add(vt6Var);
        PhotoViewer.r0().T1(null, this.a, null);
        PhotoViewer.r0().o1(arrayList, 0, 1, false, new it5(this, arrayList), null);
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
        vg8 vg8Var = new vg8(0, null, hashMap, arrayList, 1, false, null, this.S);
        ?? obj = new Object();
        obj.d = this;
        obj.b = hashMap;
        obj.c = arrayList;
        vg8Var.t0 = obj;
        vg8Var.l0(1, false);
        vg8Var.q0 = this.b.getInitialSearchString();
        boolean z = this.T;
        e eVar = this.a;
        if (z) {
            eVar.showAsSheet(vg8Var);
        } else {
            eVar.presentFragment(vg8Var);
        }
    }

    public final void r(boolean z, Bitmap bitmap, ca7 ca7Var) {
        TLRPC.VideoSize videoSize;
        if (bitmap != null) {
            this.O = null;
            this.N = null;
            this.E = null;
            this.y = null;
            if (ca7Var == null) {
                videoSize = null;
            } else {
                videoSize = ca7Var.s;
            }
            this.P = videoSize;
            this.h = us5.U(bitmap, 800.0f, 800.0f, 80, 320, 320);
            TLRPC.PhotoSize U = us5.U(bitmap, 150.0f, 150.0f, 80, 150, 150);
            this.n = U;
            if (U != null) {
                try {
                    gf4.H(this.d);
                    Bitmap decodeFile = BitmapFactory.decodeFile(gf4.L(this.n, null, true, true).getAbsolutePath());
                    this.r = decodeFile;
                    us5.z().L(new BitmapDrawable(decodeFile), this.n.location.volume_id + "_" + this.n.location.local_id + "@50_50", true);
                } catch (Throwable unused) {
                }
            }
            bitmap.recycle();
            if (this.h != null) {
                djc.h(this.d).u(false);
                StringBuilder sb = new StringBuilder();
                sb.append(gf4.A(4));
                sb.append("/");
                sb.append(this.h.location.volume_id);
                sb.append("_");
                this.w = gp9.l(sb, this.h.location.local_id, ".jpg");
                if (this.L) {
                    if (ca7Var != null && ca7Var.r0 != null) {
                        if (this.J && !li7.s1(this.d).n4.N0.f) {
                            kt5 kt5Var = this.b;
                            if (kt5Var != null) {
                                kt5Var.P(z, true);
                            }
                            kt5 kt5Var2 = this.b;
                            if (kt5Var2 != null) {
                                kt5Var2.V(null, null, 0.0d, null, this.h, this.n, this.s, null);
                                this.b.V(null, null, this.Q, this.y, this.h, this.n, this.s, this.P);
                                b();
                                return;
                            }
                            return;
                        }
                        this.E = ca7Var;
                        wmc wmcVar = ca7Var.r0;
                        long j = wmcVar.a;
                        if (j < 0) {
                            j = 0;
                        }
                        this.Q = (wmcVar.c - j) / 1000000.0d;
                        wmcVar.Y = false;
                        ru7.f(this.d).a(this, ru7.c2);
                        ru7.f(this.d).a(this, ru7.e2);
                        ru7.f(this.d).a(this, ru7.d2);
                        MediaController.y().f0(ca7Var, true, true, false);
                        this.w = null;
                        kt5 kt5Var3 = this.b;
                        if (kt5Var3 != null) {
                            kt5Var3.P(z, true);
                        }
                        this.s = true;
                    } else {
                        kt5 kt5Var4 = this.b;
                        if (kt5Var4 != null) {
                            kt5Var4.P(z, false);
                        }
                        this.s = false;
                    }
                    ru7.f(this.d).a(this, ru7.W1);
                    ru7.f(this.d).a(this, ru7.Y1);
                    ru7.f(this.d).a(this, ru7.X1);
                    if (this.w != null) {
                        gf4.H(this.d).j0(false, 16777216, this.w, true);
                    }
                }
                kt5 kt5Var5 = this.b;
                if (kt5Var5 != null) {
                    kt5Var5.V(null, null, 0.0d, null, this.h, this.n, this.s, null);
                }
            }
        }
    }

    public final void s(vt6 vt6Var) {
        Bitmap H;
        String str = vt6Var.h;
        if (str == null) {
            str = vt6Var.I;
        }
        ca7 ca7Var = null;
        if ((vt6Var.b || vt6Var.s != null) && !vt6Var.d()) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.id = 0;
            tL_message.message = "";
            tL_message.media = new TLRPC.TL_messageMediaEmpty();
            tL_message.action = new TLRPC.TL_messageActionEmpty();
            tL_message.dialog_id = 0L;
            ca7 ca7Var2 = new ca7(djc.t0, tL_message, false, false);
            TLRPC.Message message = ca7Var2.k;
            File A = gf4.A(4);
            message.attachPath = new File(A, uma.p() + "_avatar.mp4").getAbsolutePath();
            ca7Var2.r0 = vt6Var.s;
            ca7Var2.s = vt6Var.S;
            H = us5.H(vt6Var.c, null, 800.0f, 800.0f, true);
            ca7Var = ca7Var2;
        } else {
            H = us5.H(str, null, 800.0f, 800.0f, true);
        }
        r(false, H, ca7Var);
    }
}
