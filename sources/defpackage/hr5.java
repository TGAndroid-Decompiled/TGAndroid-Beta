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
public final class hr5 implements ss7 {
    public z77 H;
    public String I;
    public boolean J;
    public boolean L;
    public final boolean M;
    public s8d P;
    public k1c Q;
    public k1c R;
    public dbd S;
    public double T;
    public final boolean U;
    public boolean V;
    public boolean W;
    public boolean X;
    public byte Y;
    public final byte Z;
    public e a;
    public float a0;
    public gr5 b;
    public s12 c;
    public String f;
    public TLRPC.PhotoSize h;
    public TLRPC.PhotoSize n;
    public Bitmap r;
    public boolean s;
    public String w;
    public String x;
    public String y;
    public final int d = zhf.w0;
    public boolean K = true;
    public boolean N = true;
    public boolean O = true;
    public final ImageReceiver e = new ImageReceiver(null);

    public hr5(int i, boolean z, boolean z2) {
        this.U = z;
        this.M = z2;
        this.Z = i;
    }

    public final void a() {
        this.X = true;
        String str = this.w;
        int i = this.d;
        if (str != null) {
            le4.I(i).b(this.w, false);
        }
        if (this.x != null) {
            le4.I(i).b(this.x, false);
        }
        gr5 gr5Var = this.b;
        if (gr5Var != null) {
            gr5Var.b0();
        }
    }

    public final void b() {
        this.w = null;
        this.x = null;
        this.y = null;
        this.H = null;
        if (this.J) {
            this.e.e0(null);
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
        s12 s12Var = this.c;
        if (s12Var != null) {
            s12Var.d();
            this.c.B0();
        }
    }

    public final void d() {
        byte b;
        qh0 qh0Var;
        boolean z;
        e eVar = this.a;
        if (eVar != null && eVar.getParentActivity() != null) {
            s12 s12Var = this.c;
            if (s12Var == null) {
                s12 s12Var2 = new s12(this.a.getParentActivity(), this.a, this.V, this.W);
                this.c = s12Var2;
                if (this.U) {
                    b = 2;
                } else {
                    b = 1;
                }
                gr5 gr5Var = this.b;
                if (gr5Var != null && gr5Var.A()) {
                    gr5 gr5Var2 = this.b;
                    Objects.requireNonNull(gr5Var2);
                    qh0Var = new qh0(gr5Var2, (byte) 3);
                } else {
                    qh0Var = null;
                }
                s12Var2.c2 = b;
                s12Var2.d2 = qh0Var;
                s12Var2.e2 = false;
                g12 g12Var = s12Var2.K1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = s12Var2.s1;
                if (g12Var == null || g12Var == chatAttachAlertPhotoLayout) {
                    s12Var2.E2.setVisibility(8);
                }
                byte b2 = s12Var2.c2;
                ky0 ky0Var = s12Var2.y2;
                if (b2 == 2) {
                    ky0Var.setText(rf6.M0(2131752044, null));
                } else {
                    ky0Var.setText(rf6.M0(2131752046, null));
                }
                if (chatAttachAlertPhotoLayout != null) {
                    s12 s12Var3 = chatAttachAlertPhotoLayout.d;
                    if (s12Var3.c2 != 0 && !s12Var3.J0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    chatAttachAlertPhotoLayout.E1 = z;
                }
                s12Var = this.c;
                s12Var.g3 = new b93(this);
                s12Var.Y0 = this;
            }
            ky0 ky0Var2 = s12Var.y2;
            byte b3 = this.Y;
            if (b3 == 1) {
                ky0Var2.setText(rf6.a0("SetPhotoFor", null, 2131745041, this.P.first_name));
            } else if (b3 == 2) {
                ky0Var2.setText(rf6.a0("SuggestPhotoFor", null, 2131743819, this.P.first_name));
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        gr5 gr5Var;
        e eVar;
        String str;
        int i3 = ws7.Y1;
        int i4 = ws7.X1;
        int i5 = this.d;
        int i6 = ws7.W1;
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
                    gr5 gr5Var2 = this.b;
                    this.a0 = min;
                    gr5Var2.M(min);
                    return;
                }
                return;
            }
            int i7 = ws7.U1;
            int i8 = ws7.T1;
            int i9 = ws7.b2;
            int i10 = ws7.a2;
            if (i != i10 && i != i9 && i != i8 && i != i7) {
                int i11 = ws7.e2;
                int i12 = ws7.d2;
                int i13 = ws7.c2;
                if (i == i11) {
                    if (((z77) objArr[0]) == this.H && this.a != null) {
                        ws7.f(i5).n(this, i13);
                        ws7.f(i5).n(this, i11);
                        ws7.f(i5).n(this, i12);
                        b();
                        return;
                    }
                    return;
                } else if (i == i12) {
                    if (((z77) objArr[0]) == this.H && this.a != null) {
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
                            Bitmap r = hba.r(str3, (long) (longValue3 * 1000.0d), null, true);
                            if (r != null) {
                                le4.I(i5);
                                File M = le4.M(this.n, null, true, true);
                                if (M != null) {
                                    if (n21.a) {
                                        qe4.d("delete file " + M);
                                    }
                                    M.delete();
                                }
                                le4.I(i5);
                                File M2 = le4.M(this.h, null, true, true);
                                if (M2 != null) {
                                    if (n21.a) {
                                        qe4.d("delete file " + M2);
                                    }
                                    M2.delete();
                                }
                                this.h = sq5.U(r, 800.0f, 800.0f, 80, 320, 320);
                                TLRPC.PhotoSize U = sq5.U(r, 150.0f, 150.0f, 80, 150, 150);
                                this.n = U;
                                if (U != null) {
                                    try {
                                        le4.I(i5);
                                        Bitmap decodeFile = BitmapFactory.decodeFile(le4.M(this.n, null, true, true).getAbsolutePath());
                                        sq5.z().L(new BitmapDrawable(decodeFile), this.n.location.volume_id + "_" + this.n.location.local_id + "@50_50", true);
                                    } catch (Throwable unused) {
                                    }
                                }
                            }
                            ws7.f(i5).n(this, i13);
                            ws7.f(i5).n(this, i11);
                            ws7.f(i5).n(this, i12);
                            this.y = str3;
                            this.x = str3;
                            this.H = null;
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == i13 && ((z77) objArr[0]) == this.H && (eVar = this.a) != null) {
                    this.x = (String) objArr[1];
                    eVar.getFileLoader().j0(this.x, false, false, (int) this.H.r0.q, 33554432, false);
                    return;
                } else {
                    return;
                }
            }
            this.a0 = 1.0f;
            if (((String) objArr[0]).equals(this.w)) {
                ws7.f(i5).n(this, i10);
                ws7.f(i5).n(this, i9);
                ws7.f(i5).n(this, i8);
                ws7.f(i5).n(this, i7);
                this.w = null;
                if (i != i10 && i != i8) {
                    this.e.e0(null);
                    gr5 gr5Var3 = this.b;
                    if (gr5Var3 != null) {
                        gr5Var3.b0();
                        return;
                    }
                    return;
                }
                r(false, sq5.H(this.I, null, 800.0f, 800.0f, true), null);
                return;
            }
            return;
        }
        String str4 = (String) objArr[0];
        if (str4.equals(this.w)) {
            this.w = null;
            if (i == i6) {
                this.Q = (k1c) objArr[1];
            }
        } else if (str4.equals(this.x)) {
            this.x = null;
            if (i == i6) {
                this.R = (k1c) objArr[1];
            }
        } else {
            return;
        }
        if (this.w == null && this.x == null && this.H == null) {
            if (i == i6) {
                this.a0 = 1.0f;
            }
            ws7.f(i5).n(this, i6);
            ws7.f(i5).n(this, i3);
            ws7.f(i5).n(this, i4);
            if (i == i6 && (gr5Var = this.b) != null) {
                gr5Var.D(this.Q, this.R, this.T, this.y, this.h, this.n, this.s, this.S);
            }
            b();
        }
    }

    public final void e(ArrayList arrayList, boolean z) {
        z77 z77Var;
        boolean z2;
        Bitmap H;
        if (!arrayList.isEmpty()) {
            gba gbaVar = (gba) arrayList.get(0);
            Bitmap bitmap = null;
            if ((gbaVar.o || gbaVar.k != null) && !gbaVar.p) {
                fac facVar = new fac();
                facVar.id = 0;
                facVar.message = "";
                facVar.media = new mfc();
                facVar.action = new gac();
                facVar.dialog_id = 0L;
                z77Var = new z77(zhf.w0, facVar, false, false);
                z77Var.k.attachPath = new File(le4.B(4), oia.p() + "_avatar.mp4").getAbsolutePath();
                z77Var.r0 = gbaVar.k;
                z77Var.s = gbaVar.v;
                bitmap = sq5.H(gbaVar.e, null, 800.0f, 800.0f, true);
            } else {
                String str = gbaVar.c;
                if (str != null) {
                    H = sq5.H(str, null, 800.0f, 800.0f, true);
                } else {
                    hs6 hs6Var = gbaVar.l;
                    if (hs6Var != null) {
                        TLRPC.Photo photo = hs6Var.K;
                        ImageReceiver imageReceiver = this.e;
                        int i = this.d;
                        if (photo != null) {
                            TLRPC.PhotoSize y = le4.y(photo.sizes, pm.b1(false), false, null, false);
                            if (y != null) {
                                le4.I(i);
                                File M = le4.M(y, null, true, true);
                                this.I = M.getAbsolutePath();
                                if (!M.exists()) {
                                    le4.I(i);
                                    M = le4.M(y, null, false, true);
                                    if (!M.exists()) {
                                        M = null;
                                    }
                                }
                                if (M != null) {
                                    H = sq5.H(M.getAbsolutePath(), null, 800.0f, 800.0f, true);
                                } else {
                                    ws7.f(i).a(this, ws7.a2);
                                    ws7.f(i).a(this, ws7.b2);
                                    this.w = le4.t(null, y.location);
                                    imageReceiver.b0(tq5.j(y, gbaVar.l.K), null, null, "jpg", null, 1);
                                }
                            }
                            H = null;
                        } else if (hs6Var.C != null) {
                            File file = new File(le4.B(4), Utilities.a(gbaVar.l.C) + "." + sq5.x(gbaVar.l.C, "jpg"));
                            this.I = file.getAbsolutePath();
                            if (file.exists() && file.length() != 0) {
                                H = sq5.H(file.getAbsolutePath(), null, 800.0f, 800.0f, true);
                            } else {
                                this.w = gbaVar.l.C;
                                ws7.f(i).a(this, ws7.T1);
                                ws7.f(i).a(this, ws7.U1);
                                imageReceiver.c0(gbaVar.l.C, null, null, "jpg", 1L);
                            }
                        }
                    }
                    z2 = z;
                    z77Var = null;
                    r(z2, bitmap, z77Var);
                }
                z77Var = null;
                bitmap = H;
            }
            z2 = z;
            r(z2, bitmap, z77Var);
        }
    }

    public final boolean f(Dialog dialog) {
        s12 s12Var = this.c;
        if (s12Var == null || dialog != s12Var) {
            return false;
        }
        s12Var.s1.q0(false);
        this.c.d();
        this.c.s1.z0(true);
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
                    PhotoViewer.q0().U1(null, this.a, null);
                    o(this.f, null, pm.P0(this.f), false);
                    pm.e(this.f);
                    this.f = null;
                    return;
                } else if (i == 14) {
                    if (intent != null && intent.getData() != null) {
                        pm.h3(new b85(this, intent.getData(), (byte) 22));
                        return;
                    }
                    return;
                } else if (i == 15) {
                    p(this.f, null, true);
                    pm.e(this.f);
                    this.f = null;
                    return;
                } else {
                    return;
                }
            }
            d();
            s12 s12Var = this.c;
            if (s12Var != null) {
                s12Var.s1.E0(i, intent, this.f);
            }
            this.f = null;
        }
    }

    public final void i() {
        s12 s12Var = this.c;
        if (s12Var != null) {
            s12Var.E0();
        }
    }

    public final void j(int i, String[] strArr, int[] iArr) {
        s12 s12Var = this.c;
        if (s12Var != null) {
            if (i == 17) {
                s12Var.s1.k0(false);
                this.c.s1.o0();
            } else if (i == 4) {
                s12Var.s1.o0();
            }
        }
    }

    public final void k() {
        s12 s12Var = this.c;
        if (s12Var != null) {
            s12Var.F0();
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
                File r0 = pm.r0(null, false);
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
                qe4.g(e, true);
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
        ad8 ad8Var = new ad8(i, false, false, null);
        ad8Var.I = this.N;
        ad8Var.b0 = new ej4(this, (byte) 9);
        this.a.presentFragment(ad8Var);
    }

    public final void n(boolean z, Runnable runnable, DialogInterface.OnDismissListener onDismissListener, int i) {
        my0 my0Var;
        e eVar = this.a;
        if (eVar != null && eVar.getParentActivity() != null) {
            this.X = false;
            this.Y = i;
            boolean z2 = this.K;
            e eVar2 = this.a;
            if (z2) {
                if (eVar2 != null && eVar2.getParentActivity() != null) {
                    d();
                    s12 s12Var = this.c;
                    s12Var.b3 = this.L;
                    s12Var.X0(1, false);
                    this.c.s1.getClass();
                    ChatAttachAlertPhotoLayout.C0();
                    this.c.u0();
                    s12 s12Var2 = this.c;
                    s12Var2.U = onDismissListener;
                    byte b = this.Y;
                    if (b != 0) {
                        s12Var2.U0 = new fr5(b, this.P);
                    }
                    this.a.showDialog(s12Var2);
                    return;
                }
                return;
            }
            sy0 j = qp8.j(eVar2.getParentActivity(), false, 1, null);
            if (i == 1) {
                j.R = rf6.a0("SetPhotoFor", null, 2131745041, this.P.first_name);
                j.S = true;
            } else if (i == 2) {
                j.R = rf6.a0("SuggestPhotoFor", null, 2131743819, this.P.first_name);
                j.S = true;
            } else {
                j.R = rf6.M0(2131752046, null);
                j.S = true;
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            c50.t(null, 2131752036, arrayList, 2131232101, arrayList2);
            arrayList3.add(0);
            if (this.U) {
                c50.t(null, 2131752043, arrayList, 2131232433, arrayList2);
                arrayList3.add(4);
            }
            c50.t(null, 2131752051, arrayList, 2131232307, arrayList2);
            arrayList3.add(1);
            if (this.N) {
                c50.t(null, 2131752049, arrayList, 2131232369, arrayList2);
                arrayList3.add(2);
            }
            if (z) {
                c50.t(null, 2131751437, arrayList, 2131232123, arrayList2);
                arrayList3.add(3);
            }
            int[] iArr = new int[arrayList2.size()];
            int size = arrayList2.size();
            for (int i2 = 0; i2 < size; i2++) {
                iArr[i2] = ((Integer) arrayList2.get(i2)).intValue();
            }
            dr5 dr5Var = new dr5(this, arrayList3, runnable, (byte) 0);
            j.O = (CharSequence[]) arrayList.toArray(new CharSequence[0]);
            j.P = iArr;
            j.N = dr5Var;
            j.J0 = onDismissListener;
            this.a.showDialog(j);
            if (z) {
                int i3 = ave.k7;
                int v0 = ave.v0(null, i3, false);
                int i4 = ave.j7;
                j.s0(arrayList.size() - 1, v0, ave.v0(null, i4, false));
                int size2 = arrayList.size() - 1;
                if (size2 >= 0 && size2 < j.y0.size() && (my0Var = (my0) j.y0.get(size2)) != null && my0Var.getTextView() != null && my0Var.getImageView() != null) {
                    bwe.X(my0Var.getTextView(), i3, null);
                    bwe.s(my0Var.getImageView(), i4, null, PorterDuff.Mode.MULTIPLY);
                }
            }
        }
    }

    public final void o(String str, String str2, Pair pair, boolean z) {
        ArrayList arrayList = new ArrayList();
        ds6 ds6Var = new ds6(0, str, ((Integer) pair.first).intValue(), false, 0, 0);
        ds6Var.m(pair);
        ds6Var.b = z;
        ds6Var.c = str2;
        arrayList.add(ds6Var);
        PhotoViewer.q0().U1(null, this.a, null);
        PhotoViewer.q0().p1(arrayList, 0, 1, false, new er5(this, arrayList), null);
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
        pe8 pe8Var = new pe8(0, null, hashMap, arrayList, 1, false, null, this.V);
        pe8Var.w0 = new gk4(this, hashMap, arrayList, (byte) 10);
        pe8Var.r0(1, false);
        pe8Var.t0 = this.b.getInitialSearchString();
        boolean z = this.W;
        e eVar = this.a;
        if (z) {
            eVar.showAsSheet(pe8Var);
        } else {
            eVar.presentFragment(pe8Var);
        }
    }

    public final void r(boolean z, Bitmap bitmap, z77 z77Var) {
        dbd dbdVar;
        if (bitmap != null) {
            this.R = null;
            this.Q = null;
            this.H = null;
            this.y = null;
            if (z77Var == null) {
                dbdVar = null;
            } else {
                dbdVar = z77Var.s;
            }
            this.S = dbdVar;
            this.h = sq5.U(bitmap, 800.0f, 800.0f, 80, 320, 320);
            TLRPC.PhotoSize U = sq5.U(bitmap, 150.0f, 150.0f, 80, 150, 150);
            this.n = U;
            if (U != null) {
                try {
                    le4.I(this.d);
                    Bitmap decodeFile = BitmapFactory.decodeFile(le4.M(this.n, null, true, true).getAbsolutePath());
                    this.r = decodeFile;
                    sq5.z().L(new BitmapDrawable(decodeFile), this.n.location.volume_id + "_" + this.n.location.local_id + "@50_50", true);
                } catch (Throwable unused) {
                }
            }
            bitmap.recycle();
            if (this.h != null) {
                zhf.h(this.d).u(false);
                StringBuilder sb = new StringBuilder();
                sb.append(le4.B(4));
                sb.append("/");
                sb.append(this.h.location.volume_id);
                sb.append("_");
                this.w = loa.l(sb, this.h.location.local_id, ".jpg");
                if (this.O) {
                    if (z77Var != null && z77Var.r0 != null) {
                        if (this.M && !gg7.w1(this.d).r4.V0.f) {
                            gr5 gr5Var = this.b;
                            if (gr5Var != null) {
                                gr5Var.V(z, true);
                            }
                            gr5 gr5Var2 = this.b;
                            if (gr5Var2 != null) {
                                gr5Var2.D(null, null, 0.0d, null, this.h, this.n, this.s, null);
                                this.b.D(null, null, this.T, this.y, this.h, this.n, this.s, this.S);
                                b();
                                return;
                            }
                            return;
                        }
                        this.H = z77Var;
                        bmf bmfVar = z77Var.r0;
                        long j = bmfVar.a;
                        if (j < 0) {
                            j = 0;
                        }
                        this.T = (bmfVar.c - j) / 1000000.0d;
                        bmfVar.Z = false;
                        ws7.f(this.d).a(this, ws7.c2);
                        ws7.f(this.d).a(this, ws7.e2);
                        ws7.f(this.d).a(this, ws7.d2);
                        MediaController.x().e0(z77Var, true, true, false);
                        this.w = null;
                        gr5 gr5Var3 = this.b;
                        if (gr5Var3 != null) {
                            gr5Var3.V(z, true);
                        }
                        this.s = true;
                    } else {
                        gr5 gr5Var4 = this.b;
                        if (gr5Var4 != null) {
                            gr5Var4.V(z, false);
                        }
                        this.s = false;
                    }
                    ws7.f(this.d).a(this, ws7.W1);
                    ws7.f(this.d).a(this, ws7.Y1);
                    ws7.f(this.d).a(this, ws7.X1);
                    if (this.w != null) {
                        le4.I(this.d).k0(false, 16777216, this.w, true);
                    }
                }
                gr5 gr5Var5 = this.b;
                if (gr5Var5 != null) {
                    gr5Var5.D(null, null, 0.0d, null, this.h, this.n, this.s, null);
                }
            }
        }
    }

    public final void s(ds6 ds6Var) {
        Bitmap H;
        String str = ds6Var.h;
        if (str == null) {
            str = ds6Var.I;
        }
        z77 z77Var = null;
        if ((ds6Var.b || ds6Var.s != null) && !ds6Var.d()) {
            fac facVar = new fac();
            facVar.id = 0;
            facVar.message = "";
            facVar.media = new mfc();
            facVar.action = new gac();
            facVar.dialog_id = 0L;
            z77 z77Var2 = new z77(zhf.w0, facVar, false, false);
            fac facVar2 = z77Var2.k;
            File B = le4.B(4);
            facVar2.attachPath = new File(B, oia.p() + "_avatar.mp4").getAbsolutePath();
            z77Var2.r0 = ds6Var.s;
            z77Var2.s = ds6Var.S;
            H = sq5.H(ds6Var.c, null, 800.0f, 800.0f, true);
            z77Var = z77Var2;
        } else {
            H = sq5.H(str, null, 800.0f, 800.0f, true);
        }
        r(false, H, z77Var);
    }
}
