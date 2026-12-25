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
public final class i06 implements r28 {
    public qh7 H;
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
    public h06 b;
    public y42 c;
    public String f;
    public TLRPC.PhotoSize h;
    public TLRPC.PhotoSize n;
    public Bitmap r;
    public boolean s;
    public String w;
    public String x;
    public String y;
    public final int d = yuc.w0;
    public boolean K = true;
    public boolean N = true;
    public boolean O = true;
    public final ImageReceiver e = new ImageReceiver(null);

    public i06(int i, boolean z, boolean z2) {
        this.U = z;
        this.M = z2;
        this.Z = i;
    }

    public final void a() {
        this.X = true;
        String str = this.w;
        int i = this.d;
        if (str != null) {
            mk4.I(i).b(this.w, false);
        }
        if (this.x != null) {
            mk4.I(i).b(this.x, false);
        }
        h06 h06Var = this.b;
        if (h06Var != null) {
            h06Var.a0();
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
        y42 y42Var = this.c;
        if (y42Var != null) {
            y42Var.d();
            this.c.C0();
        }
    }

    public final void d() {
        byte b;
        si0 si0Var;
        boolean z;
        e eVar = this.a;
        if (eVar != null && eVar.getParentActivity() != null) {
            y42 y42Var = this.c;
            if (y42Var == null) {
                y42 y42Var2 = new y42(this.a.getParentActivity(), this.a, this.V, this.W);
                this.c = y42Var2;
                if (this.U) {
                    b = 2;
                } else {
                    b = 1;
                }
                h06 h06Var = this.b;
                if (h06Var != null && h06Var.C()) {
                    h06 h06Var2 = this.b;
                    Objects.requireNonNull(h06Var2);
                    si0Var = new si0(h06Var2, (byte) 3);
                } else {
                    si0Var = null;
                }
                y42Var2.c2 = b;
                y42Var2.d2 = si0Var;
                y42Var2.e2 = false;
                m42 m42Var = y42Var2.K1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = y42Var2.s1;
                if (m42Var == null || m42Var == chatAttachAlertPhotoLayout) {
                    y42Var2.E2.setVisibility(8);
                }
                byte b2 = y42Var2.c2;
                zz0 zz0Var = y42Var2.y2;
                if (b2 == 2) {
                    zz0Var.setText(uo6.M0(2131752044, null));
                } else {
                    zz0Var.setText(uo6.M0(2131752046, null));
                }
                if (chatAttachAlertPhotoLayout != null) {
                    y42 y42Var3 = chatAttachAlertPhotoLayout.d;
                    if (y42Var3.c2 != 0 && !y42Var3.J0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    chatAttachAlertPhotoLayout.E1 = z;
                }
                y42Var = this.c;
                y42Var.g3 = new e06(this);
                y42Var.Y0 = this;
            }
            zz0 zz0Var2 = y42Var.y2;
            byte b3 = this.Y;
            if (b3 == 1) {
                zz0Var2.setText(uo6.a0("SetPhotoFor", null, 2131745074, this.P.first_name));
            } else if (b3 == 2) {
                zz0Var2.setText(uo6.a0("SuggestPhotoFor", null, 2131743855, this.P.first_name));
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        h06 h06Var;
        e eVar;
        String str;
        int i3 = v28.Y1;
        int i4 = v28.X1;
        int i5 = this.d;
        int i6 = v28.W1;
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
                    h06 h06Var2 = this.b;
                    this.a0 = min;
                    h06Var2.M(min);
                    return;
                }
                return;
            }
            int i7 = v28.U1;
            int i8 = v28.T1;
            int i9 = v28.b2;
            int i10 = v28.a2;
            if (i != i10 && i != i9 && i != i8 && i != i7) {
                int i11 = v28.e2;
                int i12 = v28.d2;
                int i13 = v28.c2;
                if (i == i11) {
                    if (((qh7) objArr[0]) == this.H && this.a != null) {
                        v28.f(i5).n(this, i13);
                        v28.f(i5).n(this, i11);
                        v28.f(i5).n(this, i12);
                        b();
                        return;
                    }
                    return;
                } else if (i == i12) {
                    if (((qh7) objArr[0]) == this.H && this.a != null) {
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
                            Bitmap r = epa.r(str3, (long) (longValue3 * 1000.0d), null, true);
                            if (r != null) {
                                mk4.I(i5);
                                File M = mk4.M(this.n, null, true, true);
                                if (M != null) {
                                    if (e41.a) {
                                        rk4.d("delete file " + M);
                                    }
                                    M.delete();
                                }
                                mk4.I(i5);
                                File M2 = mk4.M(this.h, null, true, true);
                                if (M2 != null) {
                                    if (e41.a) {
                                        rk4.d("delete file " + M2);
                                    }
                                    M2.delete();
                                }
                                this.h = sz5.U(r, 800.0f, 800.0f, 80, 320, 320);
                                TLRPC.PhotoSize U = sz5.U(r, 150.0f, 150.0f, 80, 150, 150);
                                this.n = U;
                                if (U != null) {
                                    try {
                                        mk4.I(i5);
                                        Bitmap decodeFile = BitmapFactory.decodeFile(mk4.M(this.n, null, true, true).getAbsolutePath());
                                        sz5.z().L(new BitmapDrawable(decodeFile), this.n.location.volume_id + "_" + this.n.location.local_id + "@50_50", true);
                                    } catch (Throwable unused) {
                                    }
                                }
                            }
                            v28.f(i5).n(this, i13);
                            v28.f(i5).n(this, i11);
                            v28.f(i5).n(this, i12);
                            this.y = str3;
                            this.x = str3;
                            this.H = null;
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == i13 && ((qh7) objArr[0]) == this.H && (eVar = this.a) != null) {
                    this.x = (String) objArr[1];
                    eVar.getFileLoader().j0(this.x, false, false, (int) this.H.r0.q, 33554432, false);
                    return;
                } else {
                    return;
                }
            }
            this.a0 = 1.0f;
            if (((String) objArr[0]).equals(this.w)) {
                v28.f(i5).n(this, i10);
                v28.f(i5).n(this, i9);
                v28.f(i5).n(this, i8);
                v28.f(i5).n(this, i7);
                this.w = null;
                if (i != i10 && i != i8) {
                    this.e.f0(null);
                    h06 h06Var3 = this.b;
                    if (h06Var3 != null) {
                        h06Var3.a0();
                        return;
                    }
                    return;
                }
                r(false, sz5.H(this.I, null, 800.0f, 800.0f, true), null);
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
            v28.f(i5).n(this, i6);
            v28.f(i5).n(this, i3);
            v28.f(i5).n(this, i4);
            if (i == i6 && (h06Var = this.b) != null) {
                h06Var.b0(this.Q, this.R, this.T, this.y, this.h, this.n, this.s, this.S);
            }
            b();
        }
    }

    public final void e(ArrayList arrayList, boolean z) {
        qh7 qh7Var;
        boolean z2;
        Bitmap H;
        if (!arrayList.isEmpty()) {
            dpa dpaVar = (dpa) arrayList.get(0);
            Bitmap bitmap = null;
            if ((dpaVar.o || dpaVar.k != null) && !dpaVar.p) {
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.id = 0;
                tL_message.message = "";
                tL_message.media = new TLRPC.TL_messageMediaEmpty();
                tL_message.action = new TLRPC.TL_messageActionEmpty();
                tL_message.dialog_id = 0L;
                qh7Var = new qh7(yuc.w0, tL_message, false, false);
                qh7Var.k.attachPath = new File(mk4.B(4), xwa.p() + "_avatar.mp4").getAbsolutePath();
                qh7Var.r0 = dpaVar.k;
                qh7Var.s = dpaVar.v;
                bitmap = sz5.H(dpaVar.e, null, 800.0f, 800.0f, true);
            } else {
                String str = dpaVar.c;
                if (str != null) {
                    H = sz5.H(str, null, 800.0f, 800.0f, true);
                } else {
                    p17 p17Var = dpaVar.l;
                    if (p17Var != null) {
                        TLRPC.Photo photo = p17Var.K;
                        ImageReceiver imageReceiver = this.e;
                        int i = this.d;
                        if (photo != null) {
                            TLRPC.PhotoSize y = mk4.y(photo.sizes, cn.b1(false), false, null, false);
                            if (y != null) {
                                mk4.I(i);
                                File M = mk4.M(y, null, true, true);
                                this.I = M.getAbsolutePath();
                                if (!M.exists()) {
                                    mk4.I(i);
                                    M = mk4.M(y, null, false, true);
                                    if (!M.exists()) {
                                        M = null;
                                    }
                                }
                                if (M != null) {
                                    H = sz5.H(M.getAbsolutePath(), null, 800.0f, 800.0f, true);
                                } else {
                                    v28.f(i).a(this, v28.a2);
                                    v28.f(i).a(this, v28.b2);
                                    this.w = mk4.t(null, y.location);
                                    imageReceiver.c0(tz5.i(y, dpaVar.l.K), null, null, "jpg", null, 1);
                                }
                            }
                            H = null;
                        } else if (p17Var.C != null) {
                            File file = new File(mk4.B(4), Utilities.a(dpaVar.l.C) + "." + sz5.x(dpaVar.l.C, "jpg"));
                            this.I = file.getAbsolutePath();
                            if (file.exists() && file.length() != 0) {
                                H = sz5.H(file.getAbsolutePath(), null, 800.0f, 800.0f, true);
                            } else {
                                this.w = dpaVar.l.C;
                                v28.f(i).a(this, v28.T1);
                                v28.f(i).a(this, v28.U1);
                                imageReceiver.d0(dpaVar.l.C, null, null, "jpg", 1L);
                            }
                        }
                    }
                    z2 = z;
                    qh7Var = null;
                    r(z2, bitmap, qh7Var);
                }
                qh7Var = null;
                bitmap = H;
            }
            z2 = z;
            r(z2, bitmap, qh7Var);
        }
    }

    public final boolean f(Dialog dialog) {
        y42 y42Var = this.c;
        if (y42Var == null || dialog != y42Var) {
            return false;
        }
        y42Var.s1.q0(false);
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
                        cn.g3(new af5(this, intent.getData(), (byte) 22));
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
            y42 y42Var = this.c;
            if (y42Var != null) {
                y42Var.s1.F0(i, intent, this.f);
            }
            this.f = null;
        }
    }

    public final void i() {
        y42 y42Var = this.c;
        if (y42Var != null) {
            y42Var.F0();
        }
    }

    public final void j(int i, String[] strArr, int[] iArr) {
        y42 y42Var = this.c;
        if (y42Var != null) {
            if (i == 17) {
                y42Var.s1.k0(false);
                this.c.s1.o0();
            } else if (i == 4) {
                y42Var.s1.o0();
            }
        }
    }

    public final void k() {
        y42 y42Var = this.c;
        if (y42Var != null) {
            y42Var.G0();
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
                rk4.g(e, true);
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
        rn8 rn8Var = new rn8(i, false, false, null);
        rn8Var.I = this.N;
        rn8Var.b0 = new sp4(this, (byte) 10);
        this.a.presentFragment(rn8Var);
    }

    public final void n(boolean z, Runnable runnable, DialogInterface.OnDismissListener onDismissListener, int i) {
        b01 b01Var;
        e eVar = this.a;
        if (eVar != null && eVar.getParentActivity() != null) {
            this.X = false;
            this.Y = i;
            boolean z2 = this.K;
            e eVar2 = this.a;
            if (z2) {
                if (eVar2 != null && eVar2.getParentActivity() != null) {
                    d();
                    y42 y42Var = this.c;
                    y42Var.b3 = this.L;
                    y42Var.X0(1, false);
                    this.c.s1.getClass();
                    ChatAttachAlertPhotoLayout.D0();
                    this.c.v0();
                    y42 y42Var2 = this.c;
                    y42Var2.U = onDismissListener;
                    byte b = this.Y;
                    if (b != 0) {
                        y42Var2.U0 = new g06(b, this.P);
                    }
                    this.a.showDialog(y42Var2);
                    return;
                }
                return;
            }
            h01 j = k09.j(eVar2.getParentActivity(), false, 1, null);
            if (i == 1) {
                j.R = uo6.a0("SetPhotoFor", null, 2131745074, this.P.first_name);
                j.S = true;
            } else if (i == 2) {
                j.R = uo6.a0("SuggestPhotoFor", null, 2131743855, this.P.first_name);
                j.S = true;
            } else {
                j.R = uo6.M0(2131752046, null);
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
            d06 d06Var = new d06(this, arrayList3, runnable, (byte) 0);
            j.O = (CharSequence[]) arrayList.toArray(new CharSequence[0]);
            j.P = iArr;
            j.N = d06Var;
            j.J0 = onDismissListener;
            this.a.showDialog(j);
            if (z) {
                int i3 = d7c.k7;
                int v0 = d7c.v0(null, i3, false);
                int i4 = d7c.j7;
                j.s0(arrayList.size() - 1, v0, d7c.v0(null, i4, false));
                int size2 = arrayList.size() - 1;
                if (size2 >= 0 && size2 < j.y0.size() && (b01Var = (b01) j.y0.get(size2)) != null && b01Var.getTextView() != null && b01Var.getImageView() != null) {
                    f8c.X(b01Var.getTextView(), i3, null);
                    f8c.s(b01Var.getImageView(), i4, null, PorterDuff.Mode.MULTIPLY);
                }
            }
        }
    }

    public final void o(String str, String str2, Pair pair, boolean z) {
        ArrayList arrayList = new ArrayList();
        l17 l17Var = new l17(0, str, ((Integer) pair.first).intValue(), false, 0, 0);
        l17Var.m(pair);
        l17Var.b = z;
        l17Var.c = str2;
        arrayList.add(l17Var);
        PhotoViewer.r0().U1(null, this.a, null);
        PhotoViewer.r0().p1(arrayList, 0, 1, false, new f06(this, arrayList), null);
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
        gp8 gp8Var = new gp8(0, null, hashMap, arrayList, 1, false, null, this.V);
        ?? obj = new Object();
        obj.d = this;
        obj.b = hashMap;
        obj.c = arrayList;
        gp8Var.w0 = obj;
        gp8Var.r0(1, false);
        gp8Var.t0 = this.b.getInitialSearchString();
        boolean z = this.W;
        e eVar = this.a;
        if (z) {
            eVar.showAsSheet(gp8Var);
        } else {
            eVar.presentFragment(gp8Var);
        }
    }

    public final void r(boolean z, Bitmap bitmap, qh7 qh7Var) {
        TLRPC.VideoSize videoSize;
        if (bitmap != null) {
            this.R = null;
            this.Q = null;
            this.H = null;
            this.y = null;
            if (qh7Var == null) {
                videoSize = null;
            } else {
                videoSize = qh7Var.s;
            }
            this.S = videoSize;
            this.h = sz5.U(bitmap, 800.0f, 800.0f, 80, 320, 320);
            TLRPC.PhotoSize U = sz5.U(bitmap, 150.0f, 150.0f, 80, 150, 150);
            this.n = U;
            if (U != null) {
                try {
                    mk4.I(this.d);
                    Bitmap decodeFile = BitmapFactory.decodeFile(mk4.M(this.n, null, true, true).getAbsolutePath());
                    this.r = decodeFile;
                    sz5.z().L(new BitmapDrawable(decodeFile), this.n.location.volume_id + "_" + this.n.location.local_id + "@50_50", true);
                } catch (Throwable unused) {
                }
            }
            bitmap.recycle();
            if (this.h != null) {
                yuc.h(this.d).u(false);
                StringBuilder sb = new StringBuilder();
                sb.append(mk4.B(4));
                sb.append("/");
                sb.append(this.h.location.volume_id);
                sb.append("_");
                this.w = bxb.j(sb, this.h.location.local_id, ".jpg");
                if (this.O) {
                    if (qh7Var != null && qh7Var.r0 != null) {
                        if (this.M && !cq7.w1(this.d).r4.S0.f) {
                            h06 h06Var = this.b;
                            if (h06Var != null) {
                                h06Var.U(z, true);
                            }
                            h06 h06Var2 = this.b;
                            if (h06Var2 != null) {
                                h06Var2.b0(null, null, 0.0d, null, this.h, this.n, this.s, null);
                                this.b.b0(null, null, this.T, this.y, this.h, this.n, this.s, this.S);
                                b();
                                return;
                            }
                            return;
                        }
                        this.H = qh7Var;
                        bzc bzcVar = qh7Var.r0;
                        long j = bzcVar.a;
                        if (j < 0) {
                            j = 0;
                        }
                        this.T = (bzcVar.c - j) / 1000000.0d;
                        bzcVar.Z = false;
                        v28.f(this.d).a(this, v28.c2);
                        v28.f(this.d).a(this, v28.e2);
                        v28.f(this.d).a(this, v28.d2);
                        MediaController.x().e0(qh7Var, true, true, false);
                        this.w = null;
                        h06 h06Var3 = this.b;
                        if (h06Var3 != null) {
                            h06Var3.U(z, true);
                        }
                        this.s = true;
                    } else {
                        h06 h06Var4 = this.b;
                        if (h06Var4 != null) {
                            h06Var4.U(z, false);
                        }
                        this.s = false;
                    }
                    v28.f(this.d).a(this, v28.W1);
                    v28.f(this.d).a(this, v28.Y1);
                    v28.f(this.d).a(this, v28.X1);
                    if (this.w != null) {
                        mk4.I(this.d).k0(false, 16777216, this.w, true);
                    }
                }
                h06 h06Var5 = this.b;
                if (h06Var5 != null) {
                    h06Var5.b0(null, null, 0.0d, null, this.h, this.n, this.s, null);
                }
            }
        }
    }

    public final void s(l17 l17Var) {
        Bitmap H;
        String str = l17Var.h;
        if (str == null) {
            str = l17Var.I;
        }
        qh7 qh7Var = null;
        if ((l17Var.b || l17Var.s != null) && !l17Var.d()) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.id = 0;
            tL_message.message = "";
            tL_message.media = new TLRPC.TL_messageMediaEmpty();
            tL_message.action = new TLRPC.TL_messageActionEmpty();
            tL_message.dialog_id = 0L;
            qh7 qh7Var2 = new qh7(yuc.w0, tL_message, false, false);
            TLRPC.Message message = qh7Var2.k;
            File B = mk4.B(4);
            message.attachPath = new File(B, xwa.p() + "_avatar.mp4").getAbsolutePath();
            qh7Var2.r0 = l17Var.s;
            qh7Var2.s = l17Var.S;
            H = sz5.H(l17Var.c, null, 800.0f, 800.0f, true);
            qh7Var = qh7Var2;
        } else {
            H = sz5.H(str, null, 800.0f, 800.0f, true);
        }
        r(false, H, qh7Var);
    }
}
