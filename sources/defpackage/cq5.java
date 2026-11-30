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
public final class cq5 implements hq7 {
    public a77 E;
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
    public bq5 b;
    public s12 c;
    public String f;
    public TLRPC.PhotoSize h;
    public TLRPC.PhotoSize n;
    public Bitmap r;
    public boolean s;
    public String w;
    public String x;
    public String y;
    public final int d = wec.t0;
    public boolean H = true;
    public boolean K = true;
    public boolean L = true;
    public final ImageReceiver e = new ImageReceiver(null);

    public cq5(int i, boolean z, boolean z2) {
        this.R = z;
        this.J = z2;
        this.W = i;
    }

    public final void a() {
        this.U = true;
        String str = this.w;
        int i = this.d;
        if (str != null) {
            zc4.H(i).b(this.w, false);
        }
        if (this.x != null) {
            zc4.H(i).b(this.x, false);
        }
        bq5 bq5Var = this.b;
        if (bq5Var != null) {
            bq5Var.S();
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
        s12 s12Var = this.c;
        if (s12Var != null) {
            s12Var.H();
            this.c.f1();
        }
    }

    public final void d() {
        byte b;
        yf0 yf0Var;
        boolean z;
        e eVar = this.a;
        if (eVar != null && eVar.getParentActivity() != null) {
            s12 s12Var = this.c;
            if (s12Var == null) {
                s12 s12Var2 = new s12(this.a.getParentActivity(), this.a, this.S, this.T);
                this.c = s12Var2;
                if (this.R) {
                    b = 2;
                } else {
                    b = 1;
                }
                bq5 bq5Var = this.b;
                if (bq5Var != null && bq5Var.w()) {
                    bq5 bq5Var2 = this.b;
                    Objects.requireNonNull(bq5Var2);
                    yf0Var = new yf0(bq5Var2, (byte) 2);
                } else {
                    yf0Var = null;
                }
                s12Var2.N2 = b;
                s12Var2.O2 = yf0Var;
                s12Var2.P2 = false;
                k12 k12Var = s12Var2.v2;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = s12Var2.d2;
                if (k12Var == null || k12Var == chatAttachAlertPhotoLayout) {
                    s12Var2.u3.setVisibility(8);
                }
                byte b2 = s12Var2.N2;
                TextView textView = s12Var2.g3;
                if (b2 == 2) {
                    textView.setText(xd6.M0(2131752078, null));
                } else {
                    textView.setText(xd6.M0(2131752080, null));
                }
                if (chatAttachAlertPhotoLayout != null) {
                    s12 s12Var3 = chatAttachAlertPhotoLayout.b;
                    if (s12Var3.N2 != 0 && !s12Var3.z1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    chatAttachAlertPhotoLayout.l1 = z;
                }
                s12Var = this.c;
                s12Var.W3 = new yp5(this);
                s12Var.O1 = this;
            }
            TextView textView2 = s12Var.g3;
            byte b3 = this.V;
            if (b3 == 1) {
                textView2.setText(xd6.a0("SetPhotoFor", null, 2131745238, this.M.first_name));
            } else if (b3 == 2) {
                textView2.setText(xd6.a0("SuggestPhotoFor", null, 2131744051, this.M.first_name));
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        bq5 bq5Var;
        e eVar;
        String str;
        int i3 = lq7.W1;
        int i4 = lq7.V1;
        int i5 = this.d;
        int i6 = lq7.U1;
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
                    bq5 bq5Var2 = this.b;
                    this.X = min;
                    bq5Var2.G(min);
                    return;
                }
                return;
            }
            int i7 = lq7.S1;
            int i8 = lq7.R1;
            int i9 = lq7.Z1;
            int i10 = lq7.Y1;
            if (i != i10 && i != i9 && i != i8 && i != i7) {
                int i11 = lq7.c2;
                int i12 = lq7.b2;
                int i13 = lq7.a2;
                if (i == i11) {
                    if (((a77) objArr[0]) == this.E && this.a != null) {
                        lq7.f(i5).n(this, i13);
                        lq7.f(i5).n(this, i11);
                        lq7.f(i5).n(this, i12);
                        b();
                        return;
                    }
                    return;
                } else if (i == i12) {
                    if (((a77) objArr[0]) == this.E && this.a != null) {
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
                            Bitmap r = kba.r(str3, (long) (longValue3 * 1000.0d), null, true);
                            if (r != null) {
                                zc4.H(i5);
                                File K = zc4.K(this.n, null, true, true);
                                if (K != null) {
                                    if (g11.a) {
                                        ed4.d("delete file " + K);
                                    }
                                    K.delete();
                                }
                                zc4.H(i5);
                                File K2 = zc4.K(this.h, null, true, true);
                                if (K2 != null) {
                                    if (g11.a) {
                                        ed4.d("delete file " + K2);
                                    }
                                    K2.delete();
                                }
                                this.h = lp5.T(r, 800.0f, 800.0f, 80, 320, 320);
                                TLRPC.PhotoSize T = lp5.T(r, 150.0f, 150.0f, 80, 150, 150);
                                this.n = T;
                                if (T != null) {
                                    try {
                                        zc4.H(i5);
                                        Bitmap decodeFile = BitmapFactory.decodeFile(zc4.K(this.n, null, true, true).getAbsolutePath());
                                        lp5.z().K(new BitmapDrawable(decodeFile), this.n.location.volume_id + "_" + this.n.location.local_id + "@50_50", true);
                                    } catch (Throwable unused) {
                                    }
                                }
                            }
                            lq7.f(i5).n(this, i13);
                            lq7.f(i5).n(this, i11);
                            lq7.f(i5).n(this, i12);
                            this.y = str3;
                            this.x = str3;
                            this.E = null;
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == i13 && ((a77) objArr[0]) == this.E && (eVar = this.a) != null) {
                    this.x = (String) objArr[1];
                    eVar.getFileLoader().h0(this.x, false, false, (int) this.E.r0.q, 33554432, false);
                    return;
                } else {
                    return;
                }
            }
            this.X = 1.0f;
            if (((String) objArr[0]).equals(this.w)) {
                lq7.f(i5).n(this, i10);
                lq7.f(i5).n(this, i9);
                lq7.f(i5).n(this, i8);
                lq7.f(i5).n(this, i7);
                this.w = null;
                if (i != i10 && i != i8) {
                    this.e.g0(null);
                    bq5 bq5Var3 = this.b;
                    if (bq5Var3 != null) {
                        bq5Var3.S();
                        return;
                    }
                    return;
                }
                r(false, lp5.G(this.F, null, 800.0f, 800.0f, true), null);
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
            lq7.f(i5).n(this, i6);
            lq7.f(i5).n(this, i3);
            lq7.f(i5).n(this, i4);
            if (i == i6 && (bq5Var = this.b) != null) {
                bq5Var.T(this.N, this.O, this.Q, this.y, this.h, this.n, this.s, this.P);
            }
            b();
        }
    }

    public final void e(ArrayList arrayList, boolean z) {
        a77 a77Var;
        boolean z2;
        Bitmap G;
        if (!arrayList.isEmpty()) {
            jba jbaVar = (jba) arrayList.get(0);
            Bitmap bitmap = null;
            if ((jbaVar.o || jbaVar.k != null) && !jbaVar.p) {
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.id = 0;
                tL_message.message = "";
                tL_message.media = new TLRPC.TL_messageMediaEmpty();
                tL_message.action = new TLRPC.TL_messageActionEmpty();
                tL_message.dialog_id = 0L;
                a77Var = new a77(wec.t0, tL_message, false, false);
                a77Var.k.attachPath = new File(zc4.A(4), qia.p() + "_avatar.mp4").getAbsolutePath();
                a77Var.r0 = jbaVar.k;
                a77Var.s = jbaVar.v;
                bitmap = lp5.G(jbaVar.e, null, 800.0f, 800.0f, true);
            } else {
                String str = jbaVar.c;
                if (str != null) {
                    G = lp5.G(str, null, 800.0f, 800.0f, true);
                } else {
                    yq6 yq6Var = jbaVar.l;
                    if (yq6Var != null) {
                        TLRPC.Photo photo = yq6Var.K;
                        ImageReceiver imageReceiver = this.e;
                        int i = this.d;
                        if (photo != null) {
                            TLRPC.PhotoSize x = zc4.x(photo.sizes, hl.Z0(false), false, null, false);
                            if (x != null) {
                                zc4.H(i);
                                File K = zc4.K(x, null, true, true);
                                this.F = K.getAbsolutePath();
                                if (!K.exists()) {
                                    zc4.H(i);
                                    K = zc4.K(x, null, false, true);
                                    if (!K.exists()) {
                                        K = null;
                                    }
                                }
                                if (K != null) {
                                    G = lp5.G(K.getAbsolutePath(), null, 800.0f, 800.0f, true);
                                } else {
                                    lq7.f(i).a(this, lq7.Y1);
                                    lq7.f(i).a(this, lq7.Z1);
                                    this.w = zc4.s(null, x.location);
                                    imageReceiver.d0(mp5.i(x, jbaVar.l.K), null, null, "jpg", null, 1);
                                }
                            }
                            G = null;
                        } else if (yq6Var.C != null) {
                            File file = new File(zc4.A(4), Utilities.a(jbaVar.l.C) + "." + lp5.x(jbaVar.l.C, "jpg"));
                            this.F = file.getAbsolutePath();
                            if (file.exists() && file.length() != 0) {
                                G = lp5.G(file.getAbsolutePath(), null, 800.0f, 800.0f, true);
                            } else {
                                this.w = jbaVar.l.C;
                                lq7.f(i).a(this, lq7.R1);
                                lq7.f(i).a(this, lq7.S1);
                                imageReceiver.e0(jbaVar.l.C, null, null, "jpg", 1L);
                            }
                        }
                    }
                    z2 = z;
                    a77Var = null;
                    r(z2, bitmap, a77Var);
                }
                a77Var = null;
                bitmap = G;
            }
            z2 = z;
            r(z2, bitmap, a77Var);
        }
    }

    public final boolean f(Dialog dialog) {
        s12 s12Var = this.c;
        if (s12Var == null || dialog != s12Var) {
            return false;
        }
        s12Var.d2.c0(false);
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
                    o(this.f, null, hl.O0(this.f), false);
                    hl.e(this.f);
                    this.f = null;
                    return;
                } else if (i == 14) {
                    if (intent != null && intent.getData() != null) {
                        hl.d3(new qi5(this, intent.getData(), (byte) 10));
                        return;
                    }
                    return;
                } else if (i == 15) {
                    p(this.f, null, true);
                    hl.e(this.f);
                    this.f = null;
                    return;
                } else {
                    return;
                }
            }
            d();
            s12 s12Var = this.c;
            if (s12Var != null) {
                s12Var.d2.k0(i, intent, this.f);
            }
            this.f = null;
        }
    }

    public final void i() {
        s12 s12Var = this.c;
        if (s12Var != null) {
            s12Var.h1();
        }
    }

    public final void j(int i, String[] strArr, int[] iArr) {
        s12 s12Var = this.c;
        if (s12Var != null) {
            if (i == 17) {
                s12Var.d2.V(false);
                this.c.d2.a0();
            } else if (i == 4) {
                s12Var.d2.a0();
            }
        }
    }

    public final void k() {
        s12 s12Var = this.c;
        if (s12Var != null) {
            s12Var.i1();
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
                File r0 = hl.r0(null, false);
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
                ed4.g(e, true);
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
        bb8 bb8Var = new bb8(i, false, false, null);
        bb8Var.F = this.K;
        bb8Var.Y = new zh4(this, (byte) 9);
        this.a.presentFragment(bb8Var);
    }

    public final void n(boolean z, Runnable runnable, DialogInterface.OnDismissListener onDismissListener, int i) {
        hx0 hx0Var;
        e eVar = this.a;
        if (eVar != null && eVar.getParentActivity() != null) {
            this.U = false;
            this.V = i;
            boolean z2 = this.H;
            e eVar2 = this.a;
            if (z2) {
                if (eVar2 != null && eVar2.getParentActivity() != null) {
                    d();
                    s12 s12Var = this.c;
                    s12Var.R3 = this.I;
                    s12Var.u1(1, false);
                    this.c.d2.getClass();
                    ChatAttachAlertPhotoLayout.i0();
                    this.c.a1();
                    s12 s12Var2 = this.c;
                    s12Var2.I0 = onDismissListener;
                    byte b = this.V;
                    if (b != 0) {
                        s12Var2.K1 = new aq5(b, this.M);
                    }
                    this.a.showDialog(s12Var2);
                    return;
                }
                return;
            }
            nx0 i2 = tn8.i(eVar2.getParentActivity(), false, 1, null);
            if (i == 1) {
                i2.P = xd6.a0("SetPhotoFor", null, 2131745238, this.M.first_name);
                i2.Q = true;
            } else if (i == 2) {
                i2.P = xd6.a0("SuggestPhotoFor", null, 2131744051, this.M.first_name);
                i2.Q = true;
            } else {
                i2.P = xd6.M0(2131752080, null);
                i2.Q = true;
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            b00.s(null, 2131752070, arrayList, 2131232094, arrayList2);
            arrayList3.add(0);
            if (this.R) {
                b00.s(null, 2131752077, arrayList, 2131232426, arrayList2);
                arrayList3.add(4);
            }
            b00.s(null, 2131752085, arrayList, 2131232300, arrayList2);
            arrayList3.add(1);
            if (this.K) {
                b00.s(null, 2131752083, arrayList, 2131232362, arrayList2);
                arrayList3.add(2);
            }
            if (z) {
                b00.s(null, 2131751471, arrayList, 2131232116, arrayList2);
                arrayList3.add(3);
            }
            int[] iArr = new int[arrayList2.size()];
            int size = arrayList2.size();
            for (int i3 = 0; i3 < size; i3++) {
                iArr[i3] = ((Integer) arrayList2.get(i3)).intValue();
            }
            xp5 xp5Var = new xp5(this, arrayList3, runnable, (byte) 0);
            i2.M = (CharSequence[]) arrayList.toArray(new CharSequence[0]);
            i2.N = iArr;
            i2.L = xp5Var;
            i2.I0 = onDismissListener;
            this.a.showDialog(i2);
            if (z) {
                int i4 = xrb.q7;
                int w0 = xrb.w0(null, i4, false);
                int i5 = xrb.p7;
                i2.x0(arrayList.size() - 1, w0, xrb.w0(null, i5, false));
                int size2 = arrayList.size() - 1;
                if (size2 >= 0 && size2 < i2.x0.size() && (hx0Var = (hx0) i2.x0.get(size2)) != null && hx0Var.getTextView() != null && hx0Var.getImageView() != null) {
                    vsb.X(hx0Var.getTextView(), i4, null);
                    vsb.s(hx0Var.getImageView(), i5, null, PorterDuff.Mode.MULTIPLY);
                }
            }
        }
    }

    public final void o(String str, String str2, Pair pair, boolean z) {
        ArrayList arrayList = new ArrayList();
        uq6 uq6Var = new uq6(0, str, ((Integer) pair.first).intValue(), false, 0, 0);
        uq6Var.m(pair);
        uq6Var.b = z;
        uq6Var.c = str2;
        arrayList.add(uq6Var);
        PhotoViewer.r0().T1(null, this.a, null);
        PhotoViewer.r0().o1(arrayList, 0, 1, false, new zp5(this, arrayList), null);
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
        qc8 qc8Var = new qc8(0, null, hashMap, arrayList, 1, false, null, this.S);
        ?? obj = new Object();
        obj.d = this;
        obj.b = hashMap;
        obj.c = arrayList;
        qc8Var.t0 = obj;
        qc8Var.j0(1, false);
        qc8Var.q0 = this.b.getInitialSearchString();
        boolean z = this.T;
        e eVar = this.a;
        if (z) {
            eVar.showAsSheet(qc8Var);
        } else {
            eVar.presentFragment(qc8Var);
        }
    }

    public final void r(boolean z, Bitmap bitmap, a77 a77Var) {
        TLRPC.VideoSize videoSize;
        if (bitmap != null) {
            this.O = null;
            this.N = null;
            this.E = null;
            this.y = null;
            if (a77Var == null) {
                videoSize = null;
            } else {
                videoSize = a77Var.s;
            }
            this.P = videoSize;
            this.h = lp5.T(bitmap, 800.0f, 800.0f, 80, 320, 320);
            TLRPC.PhotoSize T = lp5.T(bitmap, 150.0f, 150.0f, 80, 150, 150);
            this.n = T;
            if (T != null) {
                try {
                    zc4.H(this.d);
                    Bitmap decodeFile = BitmapFactory.decodeFile(zc4.K(this.n, null, true, true).getAbsolutePath());
                    this.r = decodeFile;
                    lp5.z().K(new BitmapDrawable(decodeFile), this.n.location.volume_id + "_" + this.n.location.local_id + "@50_50", true);
                } catch (Throwable unused) {
                }
            }
            bitmap.recycle();
            if (this.h != null) {
                wec.h(this.d).u(false);
                StringBuilder sb = new StringBuilder();
                sb.append(zc4.A(4));
                sb.append("/");
                sb.append(this.h.location.volume_id);
                sb.append("_");
                this.w = jl9.k(sb, this.h.location.local_id, ".jpg");
                if (this.L) {
                    if (a77Var != null && a77Var.r0 != null) {
                        if (this.J && !ef7.s1(this.d).l4.M0.f) {
                            bq5 bq5Var = this.b;
                            if (bq5Var != null) {
                                bq5Var.N(z, true);
                            }
                            bq5 bq5Var2 = this.b;
                            if (bq5Var2 != null) {
                                bq5Var2.T(null, null, 0.0d, null, this.h, this.n, this.s, null);
                                this.b.T(null, null, this.Q, this.y, this.h, this.n, this.s, this.P);
                                b();
                                return;
                            }
                            return;
                        }
                        this.E = a77Var;
                        nic nicVar = a77Var.r0;
                        long j = nicVar.a;
                        if (j < 0) {
                            j = 0;
                        }
                        this.Q = (nicVar.c - j) / 1000000.0d;
                        nicVar.Y = false;
                        lq7.f(this.d).a(this, lq7.a2);
                        lq7.f(this.d).a(this, lq7.c2);
                        lq7.f(this.d).a(this, lq7.b2);
                        MediaController.z().j0(a77Var, true, true, false);
                        this.w = null;
                        bq5 bq5Var3 = this.b;
                        if (bq5Var3 != null) {
                            bq5Var3.N(z, true);
                        }
                        this.s = true;
                    } else {
                        bq5 bq5Var4 = this.b;
                        if (bq5Var4 != null) {
                            bq5Var4.N(z, false);
                        }
                        this.s = false;
                    }
                    lq7.f(this.d).a(this, lq7.U1);
                    lq7.f(this.d).a(this, lq7.W1);
                    lq7.f(this.d).a(this, lq7.V1);
                    if (this.w != null) {
                        zc4.H(this.d).i0(false, 16777216, this.w, true);
                    }
                }
                bq5 bq5Var5 = this.b;
                if (bq5Var5 != null) {
                    bq5Var5.T(null, null, 0.0d, null, this.h, this.n, this.s, null);
                }
            }
        }
    }

    public final void s(uq6 uq6Var) {
        Bitmap G;
        String str = uq6Var.h;
        if (str == null) {
            str = uq6Var.I;
        }
        a77 a77Var = null;
        if ((uq6Var.b || uq6Var.s != null) && !uq6Var.d()) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.id = 0;
            tL_message.message = "";
            tL_message.media = new TLRPC.TL_messageMediaEmpty();
            tL_message.action = new TLRPC.TL_messageActionEmpty();
            tL_message.dialog_id = 0L;
            a77 a77Var2 = new a77(wec.t0, tL_message, false, false);
            TLRPC.Message message = a77Var2.k;
            File A = zc4.A(4);
            message.attachPath = new File(A, qia.p() + "_avatar.mp4").getAbsolutePath();
            a77Var2.r0 = uq6Var.s;
            a77Var2.s = uq6Var.S;
            G = lp5.G(uq6Var.c, null, 800.0f, 800.0f, true);
            a77Var = a77Var2;
        } else {
            G = lp5.G(str, null, 800.0f, 800.0f, true);
        }
        r(false, G, a77Var);
    }
}
