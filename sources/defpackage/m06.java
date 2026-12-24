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
public final class m06 implements f38 {
    public fi7 H;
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
    public l06 b;
    public a52 c;
    public String f;
    public TLRPC.PhotoSize h;
    public TLRPC.PhotoSize n;
    public Bitmap r;
    public boolean s;
    public String w;
    public String x;
    public String y;
    public final int d = hwc.w0;
    public boolean K = true;
    public boolean N = true;
    public boolean O = true;
    public final ImageReceiver e = new ImageReceiver(null);

    public m06(int i, boolean z, boolean z2) {
        this.U = z;
        this.M = z2;
        this.Z = i;
    }

    public final void a() {
        this.X = true;
        String str = this.w;
        int i = this.d;
        if (str != null) {
            ok4.I(i).b(this.w, false);
        }
        if (this.x != null) {
            ok4.I(i).b(this.x, false);
        }
        l06 l06Var = this.b;
        if (l06Var != null) {
            l06Var.a0();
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
        a52 a52Var = this.c;
        if (a52Var != null) {
            a52Var.d();
            this.c.C0();
        }
    }

    public final void d() {
        byte b;
        si0 si0Var;
        boolean z;
        e eVar = this.a;
        if (eVar != null && eVar.getParentActivity() != null) {
            a52 a52Var = this.c;
            if (a52Var == null) {
                a52 a52Var2 = new a52(this.a.getParentActivity(), this.a, this.V, this.W);
                this.c = a52Var2;
                if (this.U) {
                    b = 2;
                } else {
                    b = 1;
                }
                l06 l06Var = this.b;
                if (l06Var != null && l06Var.C()) {
                    l06 l06Var2 = this.b;
                    Objects.requireNonNull(l06Var2);
                    si0Var = new si0(l06Var2, (byte) 3);
                } else {
                    si0Var = null;
                }
                a52Var2.c2 = b;
                a52Var2.d2 = si0Var;
                a52Var2.e2 = false;
                o42 o42Var = a52Var2.K1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = a52Var2.s1;
                if (o42Var == null || o42Var == chatAttachAlertPhotoLayout) {
                    a52Var2.E2.setVisibility(8);
                }
                byte b2 = a52Var2.c2;
                a01 a01Var = a52Var2.y2;
                if (b2 == 2) {
                    a01Var.setText(xo6.M0(2131752044, null));
                } else {
                    a01Var.setText(xo6.M0(2131752046, null));
                }
                if (chatAttachAlertPhotoLayout != null) {
                    a52 a52Var3 = chatAttachAlertPhotoLayout.d;
                    if (a52Var3.c2 != 0 && !a52Var3.J0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    chatAttachAlertPhotoLayout.E1 = z;
                }
                a52Var = this.c;
                a52Var.g3 = new i06(this);
                a52Var.Y0 = this;
            }
            a01 a01Var2 = a52Var.y2;
            byte b3 = this.Y;
            if (b3 == 1) {
                a01Var2.setText(xo6.a0("SetPhotoFor", null, 2131745071, this.P.first_name));
            } else if (b3 == 2) {
                a01Var2.setText(xo6.a0("SuggestPhotoFor", null, 2131743852, this.P.first_name));
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        l06 l06Var;
        e eVar;
        String str;
        int i3 = j38.Y1;
        int i4 = j38.X1;
        int i5 = this.d;
        int i6 = j38.W1;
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
                    l06 l06Var2 = this.b;
                    this.a0 = min;
                    l06Var2.M(min);
                    return;
                }
                return;
            }
            int i7 = j38.U1;
            int i8 = j38.T1;
            int i9 = j38.b2;
            int i10 = j38.a2;
            if (i != i10 && i != i9 && i != i8 && i != i7) {
                int i11 = j38.e2;
                int i12 = j38.d2;
                int i13 = j38.c2;
                if (i == i11) {
                    if (((fi7) objArr[0]) == this.H && this.a != null) {
                        j38.f(i5).n(this, i13);
                        j38.f(i5).n(this, i11);
                        j38.f(i5).n(this, i12);
                        b();
                        return;
                    }
                    return;
                } else if (i == i12) {
                    if (((fi7) objArr[0]) == this.H && this.a != null) {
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
                            Bitmap r = eqa.r(str3, (long) (longValue3 * 1000.0d), null, true);
                            if (r != null) {
                                ok4.I(i5);
                                File M = ok4.M(this.n, null, true, true);
                                if (M != null) {
                                    if (g41.a) {
                                        tk4.d("delete file " + M);
                                    }
                                    M.delete();
                                }
                                ok4.I(i5);
                                File M2 = ok4.M(this.h, null, true, true);
                                if (M2 != null) {
                                    if (g41.a) {
                                        tk4.d("delete file " + M2);
                                    }
                                    M2.delete();
                                }
                                this.h = wz5.U(r, 800.0f, 800.0f, 80, 320, 320);
                                TLRPC.PhotoSize U = wz5.U(r, 150.0f, 150.0f, 80, 150, 150);
                                this.n = U;
                                if (U != null) {
                                    try {
                                        ok4.I(i5);
                                        Bitmap decodeFile = BitmapFactory.decodeFile(ok4.M(this.n, null, true, true).getAbsolutePath());
                                        wz5.z().L(new BitmapDrawable(decodeFile), this.n.location.volume_id + "_" + this.n.location.local_id + "@50_50", true);
                                    } catch (Throwable unused) {
                                    }
                                }
                            }
                            j38.f(i5).n(this, i13);
                            j38.f(i5).n(this, i11);
                            j38.f(i5).n(this, i12);
                            this.y = str3;
                            this.x = str3;
                            this.H = null;
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == i13 && ((fi7) objArr[0]) == this.H && (eVar = this.a) != null) {
                    this.x = (String) objArr[1];
                    eVar.getFileLoader().j0(this.x, false, false, (int) this.H.r0.q, 33554432, false);
                    return;
                } else {
                    return;
                }
            }
            this.a0 = 1.0f;
            if (((String) objArr[0]).equals(this.w)) {
                j38.f(i5).n(this, i10);
                j38.f(i5).n(this, i9);
                j38.f(i5).n(this, i8);
                j38.f(i5).n(this, i7);
                this.w = null;
                if (i != i10 && i != i8) {
                    this.e.f0(null);
                    l06 l06Var3 = this.b;
                    if (l06Var3 != null) {
                        l06Var3.a0();
                        return;
                    }
                    return;
                }
                r(false, wz5.H(this.I, null, 800.0f, 800.0f, true), null);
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
            j38.f(i5).n(this, i6);
            j38.f(i5).n(this, i3);
            j38.f(i5).n(this, i4);
            if (i == i6 && (l06Var = this.b) != null) {
                l06Var.b0(this.Q, this.R, this.T, this.y, this.h, this.n, this.s, this.S);
            }
            b();
        }
    }

    public final void e(ArrayList arrayList, boolean z) {
        fi7 fi7Var;
        boolean z2;
        Bitmap H;
        if (!arrayList.isEmpty()) {
            dqa dqaVar = (dqa) arrayList.get(0);
            Bitmap bitmap = null;
            if ((dqaVar.o || dqaVar.k != null) && !dqaVar.p) {
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.id = 0;
                tL_message.message = "";
                tL_message.media = new TLRPC.TL_messageMediaEmpty();
                tL_message.action = new TLRPC.TL_messageActionEmpty();
                tL_message.dialog_id = 0L;
                fi7Var = new fi7(hwc.w0, tL_message, false, false);
                fi7Var.k.attachPath = new File(ok4.B(4), yxa.p() + "_avatar.mp4").getAbsolutePath();
                fi7Var.r0 = dqaVar.k;
                fi7Var.s = dqaVar.v;
                bitmap = wz5.H(dqaVar.e, null, 800.0f, 800.0f, true);
            } else {
                String str = dqaVar.c;
                if (str != null) {
                    H = wz5.H(str, null, 800.0f, 800.0f, true);
                } else {
                    e27 e27Var = dqaVar.l;
                    if (e27Var != null) {
                        TLRPC.Photo photo = e27Var.K;
                        ImageReceiver imageReceiver = this.e;
                        int i = this.d;
                        if (photo != null) {
                            TLRPC.PhotoSize y = ok4.y(photo.sizes, cn.b1(false), false, null, false);
                            if (y != null) {
                                ok4.I(i);
                                File M = ok4.M(y, null, true, true);
                                this.I = M.getAbsolutePath();
                                if (!M.exists()) {
                                    ok4.I(i);
                                    M = ok4.M(y, null, false, true);
                                    if (!M.exists()) {
                                        M = null;
                                    }
                                }
                                if (M != null) {
                                    H = wz5.H(M.getAbsolutePath(), null, 800.0f, 800.0f, true);
                                } else {
                                    j38.f(i).a(this, j38.a2);
                                    j38.f(i).a(this, j38.b2);
                                    this.w = ok4.t(null, y.location);
                                    imageReceiver.c0(xz5.i(y, dqaVar.l.K), null, null, "jpg", null, 1);
                                }
                            }
                            H = null;
                        } else if (e27Var.C != null) {
                            File file = new File(ok4.B(4), Utilities.a(dqaVar.l.C) + "." + wz5.x(dqaVar.l.C, "jpg"));
                            this.I = file.getAbsolutePath();
                            if (file.exists() && file.length() != 0) {
                                H = wz5.H(file.getAbsolutePath(), null, 800.0f, 800.0f, true);
                            } else {
                                this.w = dqaVar.l.C;
                                j38.f(i).a(this, j38.T1);
                                j38.f(i).a(this, j38.U1);
                                imageReceiver.d0(dqaVar.l.C, null, null, "jpg", 1L);
                            }
                        }
                    }
                    z2 = z;
                    fi7Var = null;
                    r(z2, bitmap, fi7Var);
                }
                fi7Var = null;
                bitmap = H;
            }
            z2 = z;
            r(z2, bitmap, fi7Var);
        }
    }

    public final boolean f(Dialog dialog) {
        a52 a52Var = this.c;
        if (a52Var == null || dialog != a52Var) {
            return false;
        }
        a52Var.s1.q0(false);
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
                    PhotoViewer.r0().U1(null, this.a, null);
                    o(this.f, null, cn.P0(this.f), false);
                    cn.e(this.f);
                    this.f = null;
                    return;
                } else if (i == 14) {
                    if (intent != null && intent.getData() != null) {
                        cn.g3(new ef5(this, intent.getData(), (byte) 22));
                        return;
                    }
                    return;
                } else if (i == 15) {
                    p(this.f, null, true);
                    cn.e(this.f);
                    this.f = null;
                    return;
                } else {
                    return;
                }
            }
            d();
            a52 a52Var = this.c;
            if (a52Var != null) {
                a52Var.s1.F0(i, intent, this.f);
            }
            this.f = null;
        }
    }

    public final void i() {
        a52 a52Var = this.c;
        if (a52Var != null) {
            a52Var.F0();
        }
    }

    public final void j(int i, String[] strArr, int[] iArr) {
        a52 a52Var = this.c;
        if (a52Var != null) {
            if (i == 17) {
                a52Var.s1.k0(false);
                this.c.s1.o0();
            } else if (i == 4) {
                a52Var.s1.o0();
            }
        }
    }

    public final void k() {
        a52 a52Var = this.c;
        if (a52Var != null) {
            a52Var.G0();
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
                File r0 = cn.r0(null, false);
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
                tk4.g(e, true);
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
        ro8 ro8Var = new ro8(i, false, false, null);
        ro8Var.I = this.N;
        ro8Var.b0 = new up4(this, (byte) 10);
        this.a.presentFragment(ro8Var);
    }

    public final void n(boolean z, Runnable runnable, DialogInterface.OnDismissListener onDismissListener, int i) {
        c01 c01Var;
        e eVar = this.a;
        if (eVar != null && eVar.getParentActivity() != null) {
            this.X = false;
            this.Y = i;
            boolean z2 = this.K;
            e eVar2 = this.a;
            if (z2) {
                if (eVar2 != null && eVar2.getParentActivity() != null) {
                    d();
                    a52 a52Var = this.c;
                    a52Var.b3 = this.L;
                    a52Var.X0(1, false);
                    this.c.s1.getClass();
                    ChatAttachAlertPhotoLayout.D0();
                    this.c.u0();
                    a52 a52Var2 = this.c;
                    a52Var2.U = onDismissListener;
                    byte b = this.Y;
                    if (b != 0) {
                        a52Var2.U0 = new k06(b, this.P);
                    }
                    this.a.showDialog(a52Var2);
                    return;
                }
                return;
            }
            i01 j = j19.j(eVar2.getParentActivity(), false, 1, null);
            if (i == 1) {
                j.R = xo6.a0("SetPhotoFor", null, 2131745071, this.P.first_name);
                j.S = true;
            } else if (i == 2) {
                j.R = xo6.a0("SuggestPhotoFor", null, 2131743852, this.P.first_name);
                j.S = true;
            } else {
                j.R = xo6.M0(2131752046, null);
                j.S = true;
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            y50.t(null, 2131752036, arrayList, 2131232101, arrayList2);
            arrayList3.add(0);
            if (this.U) {
                y50.t(null, 2131752043, arrayList, 2131232433, arrayList2);
                arrayList3.add(4);
            }
            y50.t(null, 2131752051, arrayList, 2131232307, arrayList2);
            arrayList3.add(1);
            if (this.N) {
                y50.t(null, 2131752049, arrayList, 2131232369, arrayList2);
                arrayList3.add(2);
            }
            if (z) {
                y50.t(null, 2131751437, arrayList, 2131232123, arrayList2);
                arrayList3.add(3);
            }
            int[] iArr = new int[arrayList2.size()];
            int size = arrayList2.size();
            for (int i2 = 0; i2 < size; i2++) {
                iArr[i2] = ((Integer) arrayList2.get(i2)).intValue();
            }
            h06 h06Var = new h06(this, arrayList3, runnable, (byte) 0);
            j.O = (CharSequence[]) arrayList.toArray(new CharSequence[0]);
            j.P = iArr;
            j.N = h06Var;
            j.J0 = onDismissListener;
            this.a.showDialog(j);
            if (z) {
                int i3 = l8c.k7;
                int v0 = l8c.v0(null, i3, false);
                int i4 = l8c.j7;
                j.s0(arrayList.size() - 1, v0, l8c.v0(null, i4, false));
                int size2 = arrayList.size() - 1;
                if (size2 >= 0 && size2 < j.y0.size() && (c01Var = (c01) j.y0.get(size2)) != null && c01Var.getTextView() != null && c01Var.getImageView() != null) {
                    n9c.X(c01Var.getTextView(), i3, null);
                    n9c.s(c01Var.getImageView(), i4, null, PorterDuff.Mode.MULTIPLY);
                }
            }
        }
    }

    public final void o(String str, String str2, Pair pair, boolean z) {
        ArrayList arrayList = new ArrayList();
        a27 a27Var = new a27(0, str, ((Integer) pair.first).intValue(), false, 0, 0);
        a27Var.m(pair);
        a27Var.b = z;
        a27Var.c = str2;
        arrayList.add(a27Var);
        PhotoViewer.r0().U1(null, this.a, null);
        PhotoViewer.r0().p1(arrayList, 0, 1, false, new j06(this, arrayList), null);
        PhotoViewer.r0().T = true;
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
        gq8 gq8Var = new gq8(0, null, hashMap, arrayList, 1, false, null, this.V);
        ?? obj = new Object();
        obj.d = this;
        obj.b = hashMap;
        obj.c = arrayList;
        gq8Var.w0 = obj;
        gq8Var.r0(1, false);
        gq8Var.t0 = this.b.getInitialSearchString();
        boolean z = this.W;
        e eVar = this.a;
        if (z) {
            eVar.showAsSheet(gq8Var);
        } else {
            eVar.presentFragment(gq8Var);
        }
    }

    public final void r(boolean z, Bitmap bitmap, fi7 fi7Var) {
        TLRPC.VideoSize videoSize;
        if (bitmap != null) {
            this.R = null;
            this.Q = null;
            this.H = null;
            this.y = null;
            if (fi7Var == null) {
                videoSize = null;
            } else {
                videoSize = fi7Var.s;
            }
            this.S = videoSize;
            this.h = wz5.U(bitmap, 800.0f, 800.0f, 80, 320, 320);
            TLRPC.PhotoSize U = wz5.U(bitmap, 150.0f, 150.0f, 80, 150, 150);
            this.n = U;
            if (U != null) {
                try {
                    ok4.I(this.d);
                    Bitmap decodeFile = BitmapFactory.decodeFile(ok4.M(this.n, null, true, true).getAbsolutePath());
                    this.r = decodeFile;
                    wz5.z().L(new BitmapDrawable(decodeFile), this.n.location.volume_id + "_" + this.n.location.local_id + "@50_50", true);
                } catch (Throwable unused) {
                }
            }
            bitmap.recycle();
            if (this.h != null) {
                hwc.h(this.d).u(false);
                StringBuilder sb = new StringBuilder();
                sb.append(ok4.B(4));
                sb.append("/");
                sb.append(this.h.location.volume_id);
                sb.append("_");
                this.w = xyb.i(sb, this.h.location.local_id, ".jpg");
                if (this.O) {
                    if (fi7Var != null && fi7Var.r0 != null) {
                        if (this.M && !pq7.v1(this.d).r4.S0.f) {
                            l06 l06Var = this.b;
                            if (l06Var != null) {
                                l06Var.U(z, true);
                            }
                            l06 l06Var2 = this.b;
                            if (l06Var2 != null) {
                                l06Var2.b0(null, null, 0.0d, null, this.h, this.n, this.s, null);
                                this.b.b0(null, null, this.T, this.y, this.h, this.n, this.s, this.S);
                                b();
                                return;
                            }
                            return;
                        }
                        this.H = fi7Var;
                        n0d n0dVar = fi7Var.r0;
                        long j = n0dVar.a;
                        if (j < 0) {
                            j = 0;
                        }
                        this.T = (n0dVar.c - j) / 1000000.0d;
                        n0dVar.Z = false;
                        j38.f(this.d).a(this, j38.c2);
                        j38.f(this.d).a(this, j38.e2);
                        j38.f(this.d).a(this, j38.d2);
                        MediaController.x().e0(fi7Var, true, true, false);
                        this.w = null;
                        l06 l06Var3 = this.b;
                        if (l06Var3 != null) {
                            l06Var3.U(z, true);
                        }
                        this.s = true;
                    } else {
                        l06 l06Var4 = this.b;
                        if (l06Var4 != null) {
                            l06Var4.U(z, false);
                        }
                        this.s = false;
                    }
                    j38.f(this.d).a(this, j38.W1);
                    j38.f(this.d).a(this, j38.Y1);
                    j38.f(this.d).a(this, j38.X1);
                    if (this.w != null) {
                        ok4.I(this.d).k0(false, 16777216, this.w, true);
                    }
                }
                l06 l06Var5 = this.b;
                if (l06Var5 != null) {
                    l06Var5.b0(null, null, 0.0d, null, this.h, this.n, this.s, null);
                }
            }
        }
    }

    public final void s(a27 a27Var) {
        Bitmap H;
        String str = a27Var.h;
        if (str == null) {
            str = a27Var.I;
        }
        fi7 fi7Var = null;
        if ((a27Var.b || a27Var.s != null) && !a27Var.d()) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.id = 0;
            tL_message.message = "";
            tL_message.media = new TLRPC.TL_messageMediaEmpty();
            tL_message.action = new TLRPC.TL_messageActionEmpty();
            tL_message.dialog_id = 0L;
            fi7 fi7Var2 = new fi7(hwc.w0, tL_message, false, false);
            TLRPC.Message message = fi7Var2.k;
            File B = ok4.B(4);
            message.attachPath = new File(B, yxa.p() + "_avatar.mp4").getAbsolutePath();
            fi7Var2.r0 = a27Var.s;
            fi7Var2.s = a27Var.S;
            H = wz5.H(a27Var.c, null, 800.0f, 800.0f, true);
            fi7Var = fi7Var2;
        } else {
            H = wz5.H(str, null, 800.0f, 800.0f, true);
        }
        r(false, H, fi7Var);
    }
}
