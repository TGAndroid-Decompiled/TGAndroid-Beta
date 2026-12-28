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
public final class ou5 implements uv7 {
    public xa7 H;
    public String I;
    public boolean J;
    public boolean L;
    public final boolean M;
    public qzc P;
    public p3c Q;
    public p3c R;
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
    public nu5 b;
    public v22 c;
    public String f;
    public TLRPC.PhotoSize h;
    public TLRPC.PhotoSize n;
    public Bitmap r;
    public boolean s;
    public String w;
    public String x;
    public String y;
    public final int d = b6f.w0;
    public boolean K = true;
    public boolean N = true;
    public boolean O = true;
    public final ImageReceiver e = new ImageReceiver(null);

    public ou5(int i, boolean z, boolean z2) {
        this.U = z;
        this.M = z2;
        this.Z = i;
    }

    public final void a() {
        this.X = true;
        String str = this.w;
        int i = this.d;
        if (str != null) {
            og4.I(i).b(this.w, false);
        }
        if (this.x != null) {
            og4.I(i).b(this.x, false);
        }
        nu5 nu5Var = this.b;
        if (nu5Var != null) {
            nu5Var.c0();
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
        v22 v22Var = this.c;
        if (v22Var != null) {
            v22Var.d();
            this.c.C0();
        }
    }

    public final void d() {
        byte b;
        wh0 wh0Var;
        boolean z;
        e eVar = this.a;
        if (eVar != null && eVar.getParentActivity() != null) {
            v22 v22Var = this.c;
            if (v22Var == null) {
                v22 v22Var2 = new v22(this.a.getParentActivity(), this.a, this.V, this.W);
                this.c = v22Var2;
                if (this.U) {
                    b = 2;
                } else {
                    b = 1;
                }
                nu5 nu5Var = this.b;
                if (nu5Var != null && nu5Var.B()) {
                    nu5 nu5Var2 = this.b;
                    Objects.requireNonNull(nu5Var2);
                    wh0Var = new wh0(nu5Var2, (byte) 3);
                } else {
                    wh0Var = null;
                }
                v22Var2.c2 = b;
                v22Var2.d2 = wh0Var;
                v22Var2.e2 = false;
                j22 j22Var = v22Var2.K1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = v22Var2.s1;
                if (j22Var == null || j22Var == chatAttachAlertPhotoLayout) {
                    v22Var2.E2.setVisibility(8);
                }
                byte b2 = v22Var2.c2;
                vy0 vy0Var = v22Var2.y2;
                if (b2 == 2) {
                    vy0Var.setText(ki6.M0(2131752044, null));
                } else {
                    vy0Var.setText(ki6.M0(2131752046, null));
                }
                if (chatAttachAlertPhotoLayout != null) {
                    v22 v22Var3 = chatAttachAlertPhotoLayout.d;
                    if (v22Var3.c2 != 0 && !v22Var3.J0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    chatAttachAlertPhotoLayout.E1 = z;
                }
                v22Var = this.c;
                v22Var.g3 = new ku5(this);
                v22Var.Y0 = this;
            }
            vy0 vy0Var2 = v22Var.y2;
            byte b3 = this.Y;
            if (b3 == 1) {
                vy0Var2.setText(ki6.a0("SetPhotoFor", null, 2131745074, this.P.first_name));
            } else if (b3 == 2) {
                vy0Var2.setText(ki6.a0("SuggestPhotoFor", null, 2131743855, this.P.first_name));
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        nu5 nu5Var;
        e eVar;
        String str;
        int i3 = yv7.Y1;
        int i4 = yv7.X1;
        int i5 = this.d;
        int i6 = yv7.W1;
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
                    nu5 nu5Var2 = this.b;
                    this.a0 = min;
                    nu5Var2.N(min);
                    return;
                }
                return;
            }
            int i7 = yv7.U1;
            int i8 = yv7.T1;
            int i9 = yv7.b2;
            int i10 = yv7.a2;
            if (i != i10 && i != i9 && i != i8 && i != i7) {
                int i11 = yv7.e2;
                int i12 = yv7.d2;
                int i13 = yv7.c2;
                if (i == i11) {
                    if (((xa7) objArr[0]) == this.H && this.a != null) {
                        yv7.f(i5).n(this, i13);
                        yv7.f(i5).n(this, i11);
                        yv7.f(i5).n(this, i12);
                        b();
                        return;
                    }
                    return;
                } else if (i == i12) {
                    if (((xa7) objArr[0]) == this.H && this.a != null) {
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
                            Bitmap r = vfa.r(str3, (long) (longValue3 * 1000.0d), null, true);
                            if (r != null) {
                                og4.I(i5);
                                File M = og4.M(this.n, null, true, true);
                                if (M != null) {
                                    if (y21.a) {
                                        tg4.d("delete file " + M);
                                    }
                                    M.delete();
                                }
                                og4.I(i5);
                                File M2 = og4.M(this.h, null, true, true);
                                if (M2 != null) {
                                    if (y21.a) {
                                        tg4.d("delete file " + M2);
                                    }
                                    M2.delete();
                                }
                                this.h = xt5.U(r, 800.0f, 800.0f, 80, 320, 320);
                                TLRPC.PhotoSize U = xt5.U(r, 150.0f, 150.0f, 80, 150, 150);
                                this.n = U;
                                if (U != null) {
                                    try {
                                        og4.I(i5);
                                        Bitmap decodeFile = BitmapFactory.decodeFile(og4.M(this.n, null, true, true).getAbsolutePath());
                                        xt5.z().L(new BitmapDrawable(decodeFile), this.n.location.volume_id + "_" + this.n.location.local_id + "@50_50", true);
                                    } catch (Throwable unused) {
                                    }
                                }
                            }
                            yv7.f(i5).n(this, i13);
                            yv7.f(i5).n(this, i11);
                            yv7.f(i5).n(this, i12);
                            this.y = str3;
                            this.x = str3;
                            this.H = null;
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == i13 && ((xa7) objArr[0]) == this.H && (eVar = this.a) != null) {
                    this.x = (String) objArr[1];
                    eVar.getFileLoader().j0(this.x, false, false, (int) this.H.r0.q, 33554432, false);
                    return;
                } else {
                    return;
                }
            }
            this.a0 = 1.0f;
            if (((String) objArr[0]).equals(this.w)) {
                yv7.f(i5).n(this, i10);
                yv7.f(i5).n(this, i9);
                yv7.f(i5).n(this, i8);
                yv7.f(i5).n(this, i7);
                this.w = null;
                if (i != i10 && i != i8) {
                    this.e.e0(null);
                    nu5 nu5Var3 = this.b;
                    if (nu5Var3 != null) {
                        nu5Var3.c0();
                        return;
                    }
                    return;
                }
                r(false, xt5.H(this.I, null, 800.0f, 800.0f, true), null);
                return;
            }
            return;
        }
        String str4 = (String) objArr[0];
        if (str4.equals(this.w)) {
            this.w = null;
            if (i == i6) {
                this.Q = (p3c) objArr[1];
            }
        } else if (str4.equals(this.x)) {
            this.x = null;
            if (i == i6) {
                this.R = (p3c) objArr[1];
            }
        } else {
            return;
        }
        if (this.w == null && this.x == null && this.H == null) {
            if (i == i6) {
                this.a0 = 1.0f;
            }
            yv7.f(i5).n(this, i6);
            yv7.f(i5).n(this, i3);
            yv7.f(i5).n(this, i4);
            if (i == i6 && (nu5Var = this.b) != null) {
                nu5Var.p(this.Q, this.R, this.T, this.y, this.h, this.n, this.s, this.S);
            }
            b();
        }
    }

    public final void e(ArrayList arrayList, boolean z) {
        xa7 xa7Var;
        boolean z2;
        Bitmap H;
        if (!arrayList.isEmpty()) {
            ufa ufaVar = (ufa) arrayList.get(0);
            Bitmap bitmap = null;
            if ((ufaVar.o || ufaVar.k != null) && !ufaVar.p) {
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.id = 0;
                tL_message.message = "";
                tL_message.media = new TLRPC.TL_messageMediaEmpty();
                tL_message.action = new ibc();
                tL_message.dialog_id = 0L;
                xa7Var = new xa7(b6f.w0, tL_message, false, false);
                xa7Var.k.attachPath = new File(og4.B(4), fna.p() + "_avatar.mp4").getAbsolutePath();
                xa7Var.r0 = ufaVar.k;
                xa7Var.s = ufaVar.v;
                bitmap = xt5.H(ufaVar.e, null, 800.0f, 800.0f, true);
            } else {
                String str = ufaVar.c;
                if (str != null) {
                    H = xt5.H(str, null, 800.0f, 800.0f, true);
                } else {
                    yu6 yu6Var = ufaVar.l;
                    if (yu6Var != null) {
                        TLRPC.Photo photo = yu6Var.K;
                        ImageReceiver imageReceiver = this.e;
                        int i = this.d;
                        if (photo != null) {
                            TLRPC.PhotoSize y = og4.y(photo.sizes, nm.b1(false), false, null, false);
                            if (y != null) {
                                og4.I(i);
                                File M = og4.M(y, null, true, true);
                                this.I = M.getAbsolutePath();
                                if (!M.exists()) {
                                    og4.I(i);
                                    M = og4.M(y, null, false, true);
                                    if (!M.exists()) {
                                        M = null;
                                    }
                                }
                                if (M != null) {
                                    H = xt5.H(M.getAbsolutePath(), null, 800.0f, 800.0f, true);
                                } else {
                                    yv7.f(i).a(this, yv7.a2);
                                    yv7.f(i).a(this, yv7.b2);
                                    this.w = og4.t(null, y.location);
                                    imageReceiver.b0(yt5.i(y, ufaVar.l.K), null, null, "jpg", null, 1);
                                }
                            }
                            H = null;
                        } else if (yu6Var.C != null) {
                            File file = new File(og4.B(4), Utilities.a(ufaVar.l.C) + "." + xt5.x(ufaVar.l.C, "jpg"));
                            this.I = file.getAbsolutePath();
                            if (file.exists() && file.length() != 0) {
                                H = xt5.H(file.getAbsolutePath(), null, 800.0f, 800.0f, true);
                            } else {
                                this.w = ufaVar.l.C;
                                yv7.f(i).a(this, yv7.T1);
                                yv7.f(i).a(this, yv7.U1);
                                imageReceiver.c0(ufaVar.l.C, null, null, "jpg", 1L);
                            }
                        }
                    }
                    z2 = z;
                    xa7Var = null;
                    r(z2, bitmap, xa7Var);
                }
                xa7Var = null;
                bitmap = H;
            }
            z2 = z;
            r(z2, bitmap, xa7Var);
        }
    }

    public final boolean f(Dialog dialog) {
        v22 v22Var = this.c;
        if (v22Var == null || dialog != v22Var) {
            return false;
        }
        v22Var.s1.r0(false);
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
                    o(this.f, null, nm.P0(this.f), false);
                    nm.e(this.f);
                    this.f = null;
                    return;
                } else if (i == 14) {
                    if (intent != null && intent.getData() != null) {
                        nm.h3(new va5(this, intent.getData(), (byte) 22));
                        return;
                    }
                    return;
                } else if (i == 15) {
                    p(this.f, null, true);
                    nm.e(this.f);
                    this.f = null;
                    return;
                } else {
                    return;
                }
            }
            d();
            v22 v22Var = this.c;
            if (v22Var != null) {
                v22Var.s1.F0(i, intent, this.f);
            }
            this.f = null;
        }
    }

    public final void i() {
        v22 v22Var = this.c;
        if (v22Var != null) {
            v22Var.F0();
        }
    }

    public final void j(int i, String[] strArr, int[] iArr) {
        v22 v22Var = this.c;
        if (v22Var != null) {
            if (i == 17) {
                v22Var.s1.l0(false);
                this.c.s1.p0();
            } else if (i == 4) {
                v22Var.s1.p0();
            }
        }
    }

    public final void k() {
        v22 v22Var = this.c;
        if (v22Var != null) {
            v22Var.G0();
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
                File r0 = nm.r0(null, false);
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
                tg4.g(e, true);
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
        eg8 eg8Var = new eg8(i, false, false, null);
        eg8Var.I = this.N;
        eg8Var.b0 = new yd3(this, (byte) 18);
        this.a.presentFragment(eg8Var);
    }

    public final void n(boolean z, Runnable runnable, DialogInterface.OnDismissListener onDismissListener, int i) {
        xy0 xy0Var;
        e eVar = this.a;
        if (eVar != null && eVar.getParentActivity() != null) {
            this.X = false;
            this.Y = i;
            boolean z2 = this.K;
            e eVar2 = this.a;
            if (z2) {
                if (eVar2 != null && eVar2.getParentActivity() != null) {
                    d();
                    v22 v22Var = this.c;
                    v22Var.b3 = this.L;
                    v22Var.X0(1, false);
                    this.c.s1.getClass();
                    ChatAttachAlertPhotoLayout.D0();
                    this.c.v0();
                    v22 v22Var2 = this.c;
                    v22Var2.U = onDismissListener;
                    byte b = this.Y;
                    if (b != 0) {
                        v22Var2.U0 = new mu5(b, this.P);
                    }
                    this.a.showDialog(v22Var2);
                    return;
                }
                return;
            }
            dz0 j = vs8.j(eVar2.getParentActivity(), false, 1, null);
            if (i == 1) {
                j.R = ki6.a0("SetPhotoFor", null, 2131745074, this.P.first_name);
                j.S = true;
            } else if (i == 2) {
                j.R = ki6.a0("SuggestPhotoFor", null, 2131743855, this.P.first_name);
                j.S = true;
            } else {
                j.R = ki6.M0(2131752046, null);
                j.S = true;
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            h50.t(null, 2131752036, arrayList, 2131232101, arrayList2);
            arrayList3.add(0);
            if (this.U) {
                h50.t(null, 2131752043, arrayList, 2131232433, arrayList2);
                arrayList3.add(4);
            }
            h50.t(null, 2131752051, arrayList, 2131232307, arrayList2);
            arrayList3.add(1);
            if (this.N) {
                h50.t(null, 2131752049, arrayList, 2131232369, arrayList2);
                arrayList3.add(2);
            }
            if (z) {
                h50.t(null, 2131751437, arrayList, 2131232123, arrayList2);
                arrayList3.add(3);
            }
            int[] iArr = new int[arrayList2.size()];
            int size = arrayList2.size();
            for (int i2 = 0; i2 < size; i2++) {
                iArr[i2] = ((Integer) arrayList2.get(i2)).intValue();
            }
            ju5 ju5Var = new ju5(this, arrayList3, runnable, (byte) 0);
            j.O = (CharSequence[]) arrayList.toArray(new CharSequence[0]);
            j.P = iArr;
            j.N = ju5Var;
            j.J0 = onDismissListener;
            this.a.showDialog(j);
            if (z) {
                int i3 = aje.k7;
                int v0 = aje.v0(null, i3, false);
                int i4 = aje.j7;
                j.t0(arrayList.size() - 1, v0, aje.v0(null, i4, false));
                int size2 = arrayList.size() - 1;
                if (size2 >= 0 && size2 < j.y0.size() && (xy0Var = (xy0) j.y0.get(size2)) != null && xy0Var.getTextView() != null && xy0Var.getImageView() != null) {
                    cke.X(xy0Var.getTextView(), i3, null);
                    cke.s(xy0Var.getImageView(), i4, null, PorterDuff.Mode.MULTIPLY);
                }
            }
        }
    }

    public final void o(String str, String str2, Pair pair, boolean z) {
        ArrayList arrayList = new ArrayList();
        uu6 uu6Var = new uu6(0, str, ((Integer) pair.first).intValue(), false, 0, 0);
        uu6Var.m(pair);
        uu6Var.b = z;
        uu6Var.c = str2;
        arrayList.add(uu6Var);
        PhotoViewer.s0().U1(null, this.a, null);
        PhotoViewer.s0().p1(arrayList, 0, 1, false, new lu5(this, arrayList), null);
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
        sh8 sh8Var = new sh8(0, null, hashMap, arrayList, 1, false, null, this.V);
        sh8Var.w0 = new sm4(this, hashMap, arrayList, (byte) 10);
        sh8Var.s0(1, false);
        sh8Var.t0 = this.b.getInitialSearchString();
        boolean z = this.W;
        e eVar = this.a;
        if (z) {
            eVar.showAsSheet(sh8Var);
        } else {
            eVar.presentFragment(sh8Var);
        }
    }

    public final void r(boolean z, Bitmap bitmap, xa7 xa7Var) {
        TLRPC.VideoSize videoSize;
        if (bitmap != null) {
            this.R = null;
            this.Q = null;
            this.H = null;
            this.y = null;
            if (xa7Var == null) {
                videoSize = null;
            } else {
                videoSize = xa7Var.s;
            }
            this.S = videoSize;
            this.h = xt5.U(bitmap, 800.0f, 800.0f, 80, 320, 320);
            TLRPC.PhotoSize U = xt5.U(bitmap, 150.0f, 150.0f, 80, 150, 150);
            this.n = U;
            if (U != null) {
                try {
                    og4.I(this.d);
                    Bitmap decodeFile = BitmapFactory.decodeFile(og4.M(this.n, null, true, true).getAbsolutePath());
                    this.r = decodeFile;
                    xt5.z().L(new BitmapDrawable(decodeFile), this.n.location.volume_id + "_" + this.n.location.local_id + "@50_50", true);
                } catch (Throwable unused) {
                }
            }
            bitmap.recycle();
            if (this.h != null) {
                b6f.h(this.d).u(false);
                StringBuilder sb = new StringBuilder();
                sb.append(og4.B(4));
                sb.append("/");
                sb.append(this.h.location.volume_id);
                sb.append("_");
                this.w = emb.k(sb, this.h.location.local_id, ".jpg");
                if (this.O) {
                    if (xa7Var != null && xa7Var.r0 != null) {
                        if (this.M && !gj7.w1(this.d).r4.T0.f) {
                            nu5 nu5Var = this.b;
                            if (nu5Var != null) {
                                nu5Var.V(z, true);
                            }
                            nu5 nu5Var2 = this.b;
                            if (nu5Var2 != null) {
                                nu5Var2.p(null, null, 0.0d, null, this.h, this.n, this.s, null);
                                this.b.p(null, null, this.T, this.y, this.h, this.n, this.s, this.S);
                                b();
                                return;
                            }
                            return;
                        }
                        this.H = xa7Var;
                        daf dafVar = xa7Var.r0;
                        long j = dafVar.a;
                        if (j < 0) {
                            j = 0;
                        }
                        this.T = (dafVar.c - j) / 1000000.0d;
                        dafVar.Z = false;
                        yv7.f(this.d).a(this, yv7.c2);
                        yv7.f(this.d).a(this, yv7.e2);
                        yv7.f(this.d).a(this, yv7.d2);
                        MediaController.x().e0(xa7Var, true, true, false);
                        this.w = null;
                        nu5 nu5Var3 = this.b;
                        if (nu5Var3 != null) {
                            nu5Var3.V(z, true);
                        }
                        this.s = true;
                    } else {
                        nu5 nu5Var4 = this.b;
                        if (nu5Var4 != null) {
                            nu5Var4.V(z, false);
                        }
                        this.s = false;
                    }
                    yv7.f(this.d).a(this, yv7.W1);
                    yv7.f(this.d).a(this, yv7.Y1);
                    yv7.f(this.d).a(this, yv7.X1);
                    if (this.w != null) {
                        og4.I(this.d).k0(false, 16777216, this.w, true);
                    }
                }
                nu5 nu5Var5 = this.b;
                if (nu5Var5 != null) {
                    nu5Var5.p(null, null, 0.0d, null, this.h, this.n, this.s, null);
                }
            }
        }
    }

    public final void s(uu6 uu6Var) {
        Bitmap H;
        String str = uu6Var.h;
        if (str == null) {
            str = uu6Var.I;
        }
        xa7 xa7Var = null;
        if ((uu6Var.b || uu6Var.s != null) && !uu6Var.d()) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.id = 0;
            tL_message.message = "";
            tL_message.media = new TLRPC.TL_messageMediaEmpty();
            tL_message.action = new ibc();
            tL_message.dialog_id = 0L;
            xa7 xa7Var2 = new xa7(b6f.w0, tL_message, false, false);
            TLRPC.Message message = xa7Var2.k;
            File B = og4.B(4);
            message.attachPath = new File(B, fna.p() + "_avatar.mp4").getAbsolutePath();
            xa7Var2.r0 = uu6Var.s;
            xa7Var2.s = uu6Var.S;
            H = xt5.H(uu6Var.c, null, 800.0f, 800.0f, true);
            xa7Var = xa7Var2;
        } else {
            H = xt5.H(str, null, 800.0f, 800.0f, true);
        }
        r(false, H, xa7Var);
    }
}
