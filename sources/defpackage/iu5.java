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
public final class iu5 implements nv7 {
    public ab7 E;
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
    public hu5 b;
    public b32 c;
    public String f;
    public TLRPC.PhotoSize h;
    public TLRPC.PhotoSize n;
    public Bitmap r;
    public boolean s;
    public String w;
    public String x;
    public String y;
    public final int d = dlc.t0;
    public boolean H = true;
    public boolean K = true;
    public boolean L = true;
    public final ImageReceiver e = new ImageReceiver(null);

    public iu5(int i, boolean z, boolean z2) {
        this.R = z;
        this.J = z2;
        this.W = i;
    }

    public final void a() {
        this.U = true;
        String str = this.w;
        int i = this.d;
        if (str != null) {
            wf4.H(i).b(this.w, false);
        }
        if (this.x != null) {
            wf4.H(i).b(this.x, false);
        }
        hu5 hu5Var = this.b;
        if (hu5Var != null) {
            hu5Var.U();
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
                hu5 hu5Var = this.b;
                if (hu5Var != null && hu5Var.y()) {
                    hu5 hu5Var2 = this.b;
                    Objects.requireNonNull(hu5Var2);
                    gh0Var = new gh0(hu5Var2, (byte) 3);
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
                    ny0Var.setText(hi6.M0(2131752080, null));
                } else {
                    ny0Var.setText(hi6.M0(2131752082, null));
                }
                if (chatAttachAlertPhotoLayout != null) {
                    b32 b32Var3 = chatAttachAlertPhotoLayout.d;
                    if (b32Var3.Z1 != 0 && !b32Var3.G0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    chatAttachAlertPhotoLayout.H1 = z;
                }
                b32Var = this.c;
                b32Var.d3 = new eu5(this);
                b32Var.V0 = this;
            }
            ny0 ny0Var2 = b32Var.v2;
            byte b3 = this.V;
            if (b3 == 1) {
                ny0Var2.setText(hi6.a0("SetPhotoFor", null, 2131745152, this.M.first_name));
            } else if (b3 == 2) {
                ny0Var2.setText(hi6.a0("SuggestPhotoFor", null, 2131743962, this.M.first_name));
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        hu5 hu5Var;
        e eVar;
        String str;
        int i3 = rv7.Y1;
        int i4 = rv7.X1;
        int i5 = this.d;
        int i6 = rv7.W1;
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
                    hu5 hu5Var2 = this.b;
                    this.X = min;
                    hu5Var2.J(min);
                    return;
                }
                return;
            }
            int i7 = rv7.U1;
            int i8 = rv7.T1;
            int i9 = rv7.b2;
            int i10 = rv7.a2;
            if (i != i10 && i != i9 && i != i8 && i != i7) {
                int i11 = rv7.e2;
                int i12 = rv7.d2;
                int i13 = rv7.c2;
                if (i == i11) {
                    if (((ab7) objArr[0]) == this.E && this.a != null) {
                        rv7.f(i5).n(this, i13);
                        rv7.f(i5).n(this, i11);
                        rv7.f(i5).n(this, i12);
                        b();
                        return;
                    }
                    return;
                } else if (i == i12) {
                    if (((ab7) objArr[0]) == this.E && this.a != null) {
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
                            Bitmap r = qga.r(str3, (long) (longValue3 * 1000.0d), null, true);
                            if (r != null) {
                                wf4.H(i5);
                                File L = wf4.L(this.n, null, true, true);
                                if (L != null) {
                                    if (o21.a) {
                                        bg4.d("delete file " + L);
                                    }
                                    L.delete();
                                }
                                wf4.H(i5);
                                File L2 = wf4.L(this.h, null, true, true);
                                if (L2 != null) {
                                    if (o21.a) {
                                        bg4.d("delete file " + L2);
                                    }
                                    L2.delete();
                                }
                                this.h = rt5.U(r, 800.0f, 800.0f, 80, 320, 320);
                                TLRPC.PhotoSize U = rt5.U(r, 150.0f, 150.0f, 80, 150, 150);
                                this.n = U;
                                if (U != null) {
                                    try {
                                        wf4.H(i5);
                                        Bitmap decodeFile = BitmapFactory.decodeFile(wf4.L(this.n, null, true, true).getAbsolutePath());
                                        rt5.z().L(new BitmapDrawable(decodeFile), this.n.location.volume_id + "_" + this.n.location.local_id + "@50_50", true);
                                    } catch (Throwable unused) {
                                    }
                                }
                            }
                            rv7.f(i5).n(this, i13);
                            rv7.f(i5).n(this, i11);
                            rv7.f(i5).n(this, i12);
                            this.y = str3;
                            this.x = str3;
                            this.E = null;
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == i13 && ((ab7) objArr[0]) == this.E && (eVar = this.a) != null) {
                    this.x = (String) objArr[1];
                    eVar.getFileLoader().i0(this.x, false, false, (int) this.E.r0.q, 33554432, false);
                    return;
                } else {
                    return;
                }
            }
            this.X = 1.0f;
            if (((String) objArr[0]).equals(this.w)) {
                rv7.f(i5).n(this, i10);
                rv7.f(i5).n(this, i9);
                rv7.f(i5).n(this, i8);
                rv7.f(i5).n(this, i7);
                this.w = null;
                if (i != i10 && i != i8) {
                    this.e.g0(null);
                    hu5 hu5Var3 = this.b;
                    if (hu5Var3 != null) {
                        hu5Var3.U();
                        return;
                    }
                    return;
                }
                r(false, rt5.H(this.F, null, 800.0f, 800.0f, true), null);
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
            if (i == i6) {
                this.X = 1.0f;
            }
            rv7.f(i5).n(this, i6);
            rv7.f(i5).n(this, i3);
            rv7.f(i5).n(this, i4);
            if (i == i6 && (hu5Var = this.b) != null) {
                hu5Var.V(this.N, this.O, this.Q, this.y, this.h, this.n, this.s, this.P);
            }
            b();
        }
    }

    public final void e(ArrayList arrayList, boolean z) {
        ab7 ab7Var;
        boolean z2;
        Bitmap H;
        if (!arrayList.isEmpty()) {
            pga pgaVar = (pga) arrayList.get(0);
            Bitmap bitmap = null;
            if ((pgaVar.o || pgaVar.k != null) && !pgaVar.p) {
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.id = 0;
                tL_message.message = "";
                tL_message.media = new TLRPC.TL_messageMediaEmpty();
                tL_message.action = new TLRPC.TL_messageActionEmpty();
                tL_message.dialog_id = 0L;
                ab7Var = new ab7(dlc.t0, tL_message, false, false);
                ab7Var.k.attachPath = new File(wf4.A(4), goa.p() + "_avatar.mp4").getAbsolutePath();
                ab7Var.r0 = pgaVar.k;
                ab7Var.s = pgaVar.v;
                bitmap = rt5.H(pgaVar.e, null, 800.0f, 800.0f, true);
            } else {
                String str = pgaVar.c;
                if (str != null) {
                    H = rt5.H(str, null, 800.0f, 800.0f, true);
                } else {
                    xu6 xu6Var = pgaVar.l;
                    if (xu6Var != null) {
                        TLRPC.Photo photo = xu6Var.K;
                        ImageReceiver imageReceiver = this.e;
                        int i = this.d;
                        if (photo != null) {
                            TLRPC.PhotoSize x = wf4.x(photo.sizes, bm.a1(false), false, null, false);
                            if (x != null) {
                                wf4.H(i);
                                File L = wf4.L(x, null, true, true);
                                this.F = L.getAbsolutePath();
                                if (!L.exists()) {
                                    wf4.H(i);
                                    L = wf4.L(x, null, false, true);
                                    if (!L.exists()) {
                                        L = null;
                                    }
                                }
                                if (L != null) {
                                    H = rt5.H(L.getAbsolutePath(), null, 800.0f, 800.0f, true);
                                } else {
                                    rv7.f(i).a(this, rv7.a2);
                                    rv7.f(i).a(this, rv7.b2);
                                    this.w = wf4.s(null, x.location);
                                    imageReceiver.d0(st5.i(x, pgaVar.l.K), null, null, "jpg", null, 1);
                                }
                            }
                            H = null;
                        } else if (xu6Var.C != null) {
                            File file = new File(wf4.A(4), Utilities.a(pgaVar.l.C) + "." + rt5.x(pgaVar.l.C, "jpg"));
                            this.F = file.getAbsolutePath();
                            if (file.exists() && file.length() != 0) {
                                H = rt5.H(file.getAbsolutePath(), null, 800.0f, 800.0f, true);
                            } else {
                                this.w = pgaVar.l.C;
                                rv7.f(i).a(this, rv7.T1);
                                rv7.f(i).a(this, rv7.U1);
                                imageReceiver.e0(pgaVar.l.C, null, null, "jpg", 1L);
                            }
                        }
                    }
                    z2 = z;
                    ab7Var = null;
                    r(z2, bitmap, ab7Var);
                }
                ab7Var = null;
                bitmap = H;
            }
            z2 = z;
            r(z2, bitmap, ab7Var);
        }
    }

    public final boolean f(Dialog dialog) {
        b32 b32Var = this.c;
        if (b32Var == null || dialog != b32Var) {
            return false;
        }
        b32Var.p1.r0(false);
        this.c.d();
        this.c.p1.B0(true);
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
                    o(this.f, null, bm.O0(this.f), false);
                    bm.e(this.f);
                    this.f = null;
                    return;
                } else if (i == 14) {
                    if (intent != null && intent.getData() != null) {
                        bm.f3(new rj5(this, intent.getData(), (byte) 13));
                        return;
                    }
                    return;
                } else if (i == 15) {
                    p(this.f, null, true);
                    bm.e(this.f);
                    this.f = null;
                    return;
                } else {
                    return;
                }
            }
            d();
            b32 b32Var = this.c;
            if (b32Var != null) {
                b32Var.p1.G0(i, intent, this.f);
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
                b32Var.p1.l0(false);
                this.c.p1.p0();
            } else if (i == 4) {
                b32Var.p1.p0();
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
                File r0 = bm.r0(null, false);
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
                bg4.g(e, true);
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
        mg8 mg8Var = new mg8(i, false, false, null);
        mg8Var.F = this.K;
        mg8Var.Y = new pd3(this, (byte) 15);
        this.a.presentFragment(mg8Var);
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
                    ChatAttachAlertPhotoLayout.E0();
                    this.c.v0();
                    b32 b32Var2 = this.c;
                    b32Var2.R = onDismissListener;
                    byte b = this.V;
                    if (b != 0) {
                        b32Var2.R0 = new gu5(b, this.M);
                    }
                    this.a.showDialog(b32Var2);
                    return;
                }
                return;
            }
            vy0 i2 = ct8.i(eVar2.getParentActivity(), false, 1, null);
            if (i == 1) {
                i2.O = hi6.a0("SetPhotoFor", null, 2131745152, this.M.first_name);
                i2.P = true;
            } else if (i == 2) {
                i2.O = hi6.a0("SuggestPhotoFor", null, 2131743962, this.M.first_name);
                i2.P = true;
            } else {
                i2.O = hi6.M0(2131752082, null);
                i2.P = true;
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            o40.t(null, 2131752072, arrayList, 2131232096, arrayList2);
            arrayList3.add(0);
            if (this.R) {
                o40.t(null, 2131752079, arrayList, 2131232428, arrayList2);
                arrayList3.add(4);
            }
            o40.t(null, 2131752087, arrayList, 2131232302, arrayList2);
            arrayList3.add(1);
            if (this.K) {
                o40.t(null, 2131752085, arrayList, 2131232364, arrayList2);
                arrayList3.add(2);
            }
            if (z) {
                o40.t(null, 2131751473, arrayList, 2131232118, arrayList2);
                arrayList3.add(3);
            }
            int[] iArr = new int[arrayList2.size()];
            int size = arrayList2.size();
            for (int i3 = 0; i3 < size; i3++) {
                iArr[i3] = ((Integer) arrayList2.get(i3)).intValue();
            }
            du5 du5Var = new du5(this, arrayList3, runnable, (byte) 0);
            i2.L = (CharSequence[]) arrayList.toArray(new CharSequence[0]);
            i2.M = iArr;
            i2.K = du5Var;
            i2.G0 = onDismissListener;
            ArrayList arrayList4 = i2.v0;
            this.a.showDialog(i2);
            if (z) {
                int i4 = cyb.k7;
                int v0 = cyb.v0(null, i4, false);
                int i5 = cyb.j7;
                i2.s0(arrayList.size() - 1, v0, cyb.v0(null, i5, false));
                int size2 = arrayList.size() - 1;
                if (size2 >= 0 && size2 < arrayList4.size() && (py0Var = (py0) arrayList4.get(size2)) != null && py0Var.getTextView() != null && py0Var.getImageView() != null) {
                    ezb.X(py0Var.getTextView(), i4, null);
                    ezb.s(py0Var.getImageView(), i5, null, PorterDuff.Mode.MULTIPLY);
                }
            }
        }
    }

    public final void o(String str, String str2, Pair pair, boolean z) {
        ArrayList arrayList = new ArrayList();
        tu6 tu6Var = new tu6(0, str, ((Integer) pair.first).intValue(), false, 0, 0);
        tu6Var.m(pair);
        tu6Var.b = z;
        tu6Var.c = str2;
        arrayList.add(tu6Var);
        PhotoViewer.r0().T1(null, this.a, null);
        PhotoViewer.r0().o1(arrayList, 0, 1, false, new fu5(this, arrayList), null);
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
        zh8 zh8Var = new zh8(0, null, hashMap, arrayList, 1, false, null, this.S);
        ?? obj = new Object();
        obj.d = this;
        obj.b = hashMap;
        obj.c = arrayList;
        zh8Var.t0 = obj;
        zh8Var.l0(1, false);
        zh8Var.q0 = this.b.getInitialSearchString();
        boolean z = this.T;
        e eVar = this.a;
        if (z) {
            eVar.showAsSheet(zh8Var);
        } else {
            eVar.presentFragment(zh8Var);
        }
    }

    public final void r(boolean z, Bitmap bitmap, ab7 ab7Var) {
        TLRPC.VideoSize videoSize;
        if (bitmap != null) {
            this.O = null;
            this.N = null;
            this.E = null;
            this.y = null;
            if (ab7Var == null) {
                videoSize = null;
            } else {
                videoSize = ab7Var.s;
            }
            this.P = videoSize;
            this.h = rt5.U(bitmap, 800.0f, 800.0f, 80, 320, 320);
            TLRPC.PhotoSize U = rt5.U(bitmap, 150.0f, 150.0f, 80, 150, 150);
            this.n = U;
            if (U != null) {
                try {
                    wf4.H(this.d);
                    Bitmap decodeFile = BitmapFactory.decodeFile(wf4.L(this.n, null, true, true).getAbsolutePath());
                    this.r = decodeFile;
                    rt5.z().L(new BitmapDrawable(decodeFile), this.n.location.volume_id + "_" + this.n.location.local_id + "@50_50", true);
                } catch (Throwable unused) {
                }
            }
            bitmap.recycle();
            if (this.h != null) {
                dlc.h(this.d).u(false);
                StringBuilder sb = new StringBuilder();
                sb.append(wf4.A(4));
                sb.append("/");
                sb.append(this.h.location.volume_id);
                sb.append("_");
                this.w = ps9.k(sb, this.h.location.local_id, ".jpg");
                if (this.L) {
                    if (ab7Var != null && ab7Var.r0 != null) {
                        if (this.J && !lj7.s1(this.d).n4.M0.f) {
                            hu5 hu5Var = this.b;
                            if (hu5Var != null) {
                                hu5Var.P(z, true);
                            }
                            hu5 hu5Var2 = this.b;
                            if (hu5Var2 != null) {
                                hu5Var2.V(null, null, 0.0d, null, this.h, this.n, this.s, null);
                                this.b.V(null, null, this.Q, this.y, this.h, this.n, this.s, this.P);
                                b();
                                return;
                            }
                            return;
                        }
                        this.E = ab7Var;
                        xoc xocVar = ab7Var.r0;
                        long j = xocVar.a;
                        if (j < 0) {
                            j = 0;
                        }
                        this.Q = (xocVar.c - j) / 1000000.0d;
                        xocVar.Y = false;
                        rv7.f(this.d).a(this, rv7.c2);
                        rv7.f(this.d).a(this, rv7.e2);
                        rv7.f(this.d).a(this, rv7.d2);
                        MediaController.y().e0(ab7Var, true, true, false);
                        this.w = null;
                        hu5 hu5Var3 = this.b;
                        if (hu5Var3 != null) {
                            hu5Var3.P(z, true);
                        }
                        this.s = true;
                    } else {
                        hu5 hu5Var4 = this.b;
                        if (hu5Var4 != null) {
                            hu5Var4.P(z, false);
                        }
                        this.s = false;
                    }
                    rv7.f(this.d).a(this, rv7.W1);
                    rv7.f(this.d).a(this, rv7.Y1);
                    rv7.f(this.d).a(this, rv7.X1);
                    if (this.w != null) {
                        wf4.H(this.d).j0(false, 16777216, this.w, true);
                    }
                }
                hu5 hu5Var5 = this.b;
                if (hu5Var5 != null) {
                    hu5Var5.V(null, null, 0.0d, null, this.h, this.n, this.s, null);
                }
            }
        }
    }

    public final void s(tu6 tu6Var) {
        Bitmap H;
        String str = tu6Var.h;
        if (str == null) {
            str = tu6Var.I;
        }
        ab7 ab7Var = null;
        if ((tu6Var.b || tu6Var.s != null) && !tu6Var.d()) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.id = 0;
            tL_message.message = "";
            tL_message.media = new TLRPC.TL_messageMediaEmpty();
            tL_message.action = new TLRPC.TL_messageActionEmpty();
            tL_message.dialog_id = 0L;
            ab7 ab7Var2 = new ab7(dlc.t0, tL_message, false, false);
            TLRPC.Message message = ab7Var2.k;
            File A = wf4.A(4);
            message.attachPath = new File(A, goa.p() + "_avatar.mp4").getAbsolutePath();
            ab7Var2.r0 = tu6Var.s;
            ab7Var2.s = tu6Var.S;
            H = rt5.H(tu6Var.c, null, 800.0f, 800.0f, true);
            ab7Var = ab7Var2;
        } else {
            H = rt5.H(str, null, 800.0f, 800.0f, true);
        }
        r(false, H, ab7Var);
    }
}
