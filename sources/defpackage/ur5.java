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
public final class ur5 implements as7 {
    public u87 E;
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
    public tr5 b;
    public x22 c;
    public String f;
    public TLRPC.PhotoSize h;
    public TLRPC.PhotoSize n;
    public Bitmap r;
    public boolean s;
    public String w;
    public String x;
    public String y;
    public final int d = ygc.t0;
    public boolean H = true;
    public boolean K = true;
    public boolean L = true;
    public final ImageReceiver e = new ImageReceiver(null);

    public ur5(int i, boolean z, boolean z2) {
        this.R = z;
        this.J = z2;
        this.W = i;
    }

    public final void a() {
        this.U = true;
        String str = this.w;
        int i = this.d;
        if (str != null) {
            qe4.H(i).b(this.w, false);
        }
        if (this.x != null) {
            qe4.H(i).b(this.x, false);
        }
        tr5 tr5Var = this.b;
        if (tr5Var != null) {
            tr5Var.U();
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
        x22 x22Var = this.c;
        if (x22Var != null) {
            x22Var.d();
            this.c.C0();
        }
    }

    public final void d() {
        byte b;
        wg0 wg0Var;
        boolean z;
        e eVar = this.a;
        if (eVar != null && eVar.getParentActivity() != null) {
            x22 x22Var = this.c;
            if (x22Var == null) {
                x22 x22Var2 = new x22(this.a.getParentActivity(), this.a, this.S, this.T);
                this.c = x22Var2;
                if (this.R) {
                    b = 2;
                } else {
                    b = 1;
                }
                tr5 tr5Var = this.b;
                if (tr5Var != null && tr5Var.x()) {
                    tr5 tr5Var2 = this.b;
                    Objects.requireNonNull(tr5Var2);
                    wg0Var = new wg0(tr5Var2, (byte) 3);
                } else {
                    wg0Var = null;
                }
                x22Var2.Z1 = b;
                x22Var2.a2 = wg0Var;
                x22Var2.b2 = false;
                l22 l22Var = x22Var2.H1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = x22Var2.p1;
                if (l22Var == null || l22Var == chatAttachAlertPhotoLayout) {
                    x22Var2.B2.setVisibility(8);
                }
                byte b2 = x22Var2.Z1;
                dy0 dy0Var = x22Var2.v2;
                if (b2 == 2) {
                    dy0Var.setText(qf6.M0(2131752078, null));
                } else {
                    dy0Var.setText(qf6.M0(2131752080, null));
                }
                if (chatAttachAlertPhotoLayout != null) {
                    x22 x22Var3 = chatAttachAlertPhotoLayout.d;
                    if (x22Var3.Z1 != 0 && !x22Var3.G0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    chatAttachAlertPhotoLayout.v1 = z;
                }
                x22Var = this.c;
                x22Var.d3 = new qr5(this);
                x22Var.V0 = this;
            }
            dy0 dy0Var2 = x22Var.v2;
            byte b3 = this.V;
            if (b3 == 1) {
                dy0Var2.setText(qf6.a0("SetPhotoFor", null, 2131745230, this.M.first_name));
            } else if (b3 == 2) {
                dy0Var2.setText(qf6.a0("SuggestPhotoFor", null, 2131744042, this.M.first_name));
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        tr5 tr5Var;
        e eVar;
        String str;
        int i3 = es7.W1;
        int i4 = es7.V1;
        int i5 = this.d;
        int i6 = es7.U1;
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
                    tr5 tr5Var2 = this.b;
                    this.X = min;
                    tr5Var2.J(min);
                    return;
                }
                return;
            }
            int i7 = es7.S1;
            int i8 = es7.R1;
            int i9 = es7.Z1;
            int i10 = es7.Y1;
            if (i != i10 && i != i9 && i != i8 && i != i7) {
                int i11 = es7.c2;
                int i12 = es7.b2;
                int i13 = es7.a2;
                if (i == i11) {
                    if (((u87) objArr[0]) == this.E && this.a != null) {
                        es7.f(i5).n(this, i13);
                        es7.f(i5).n(this, i11);
                        es7.f(i5).n(this, i12);
                        b();
                        return;
                    }
                    return;
                } else if (i == i12) {
                    if (((u87) objArr[0]) == this.E && this.a != null) {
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
                            Bitmap r = dda.r(str3, (long) (longValue3 * 1000.0d), null, true);
                            if (r != null) {
                                qe4.H(i5);
                                File L = qe4.L(this.n, null, true, true);
                                if (L != null) {
                                    if (e21.a) {
                                        ve4.d("delete file " + L);
                                    }
                                    L.delete();
                                }
                                qe4.H(i5);
                                File L2 = qe4.L(this.h, null, true, true);
                                if (L2 != null) {
                                    if (e21.a) {
                                        ve4.d("delete file " + L2);
                                    }
                                    L2.delete();
                                }
                                this.h = dr5.U(r, 800.0f, 800.0f, 80, 320, 320);
                                TLRPC.PhotoSize U = dr5.U(r, 150.0f, 150.0f, 80, 150, 150);
                                this.n = U;
                                if (U != null) {
                                    try {
                                        qe4.H(i5);
                                        Bitmap decodeFile = BitmapFactory.decodeFile(qe4.L(this.n, null, true, true).getAbsolutePath());
                                        dr5.z().L(new BitmapDrawable(decodeFile), this.n.location.volume_id + "_" + this.n.location.local_id + "@50_50", true);
                                    } catch (Throwable unused) {
                                    }
                                }
                            }
                            es7.f(i5).n(this, i13);
                            es7.f(i5).n(this, i11);
                            es7.f(i5).n(this, i12);
                            this.y = str3;
                            this.x = str3;
                            this.E = null;
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == i13 && ((u87) objArr[0]) == this.E && (eVar = this.a) != null) {
                    this.x = (String) objArr[1];
                    eVar.getFileLoader().i0(this.x, false, false, (int) this.E.r0.q, 33554432, false);
                    return;
                } else {
                    return;
                }
            }
            this.X = 1.0f;
            if (((String) objArr[0]).equals(this.w)) {
                es7.f(i5).n(this, i10);
                es7.f(i5).n(this, i9);
                es7.f(i5).n(this, i8);
                es7.f(i5).n(this, i7);
                this.w = null;
                if (i != i10 && i != i8) {
                    this.e.g0(null);
                    tr5 tr5Var3 = this.b;
                    if (tr5Var3 != null) {
                        tr5Var3.U();
                        return;
                    }
                    return;
                }
                r(false, dr5.H(this.F, null, 800.0f, 800.0f, true), null);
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
            es7.f(i5).n(this, i6);
            es7.f(i5).n(this, i3);
            es7.f(i5).n(this, i4);
            if (i == i6 && (tr5Var = this.b) != null) {
                tr5Var.V(this.N, this.O, this.Q, this.y, this.h, this.n, this.s, this.P);
            }
            b();
        }
    }

    public final void e(ArrayList arrayList, boolean z) {
        u87 u87Var;
        boolean z2;
        Bitmap H;
        if (!arrayList.isEmpty()) {
            cda cdaVar = (cda) arrayList.get(0);
            Bitmap bitmap = null;
            if ((cdaVar.o || cdaVar.k != null) && !cdaVar.p) {
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.id = 0;
                tL_message.message = "";
                tL_message.media = new TLRPC.TL_messageMediaEmpty();
                tL_message.action = new TLRPC.TL_messageActionEmpty();
                tL_message.dialog_id = 0L;
                u87Var = new u87(ygc.t0, tL_message, false, false);
                u87Var.k.attachPath = new File(qe4.A(4), mka.p() + "_avatar.mp4").getAbsolutePath();
                u87Var.r0 = cdaVar.k;
                u87Var.s = cdaVar.v;
                bitmap = dr5.H(cdaVar.e, null, 800.0f, 800.0f, true);
            } else {
                String str = cdaVar.c;
                if (str != null) {
                    H = dr5.H(str, null, 800.0f, 800.0f, true);
                } else {
                    qs6 qs6Var = cdaVar.l;
                    if (qs6Var != null) {
                        TLRPC.Photo photo = qs6Var.K;
                        ImageReceiver imageReceiver = this.e;
                        int i = this.d;
                        if (photo != null) {
                            TLRPC.PhotoSize x = qe4.x(photo.sizes, pl.Z0(false), false, null, false);
                            if (x != null) {
                                qe4.H(i);
                                File L = qe4.L(x, null, true, true);
                                this.F = L.getAbsolutePath();
                                if (!L.exists()) {
                                    qe4.H(i);
                                    L = qe4.L(x, null, false, true);
                                    if (!L.exists()) {
                                        L = null;
                                    }
                                }
                                if (L != null) {
                                    H = dr5.H(L.getAbsolutePath(), null, 800.0f, 800.0f, true);
                                } else {
                                    es7.f(i).a(this, es7.Y1);
                                    es7.f(i).a(this, es7.Z1);
                                    this.w = qe4.s(null, x.location);
                                    imageReceiver.d0(er5.i(x, cdaVar.l.K), null, null, "jpg", null, 1);
                                }
                            }
                            H = null;
                        } else if (qs6Var.C != null) {
                            File file = new File(qe4.A(4), Utilities.a(cdaVar.l.C) + "." + dr5.x(cdaVar.l.C, "jpg"));
                            this.F = file.getAbsolutePath();
                            if (file.exists() && file.length() != 0) {
                                H = dr5.H(file.getAbsolutePath(), null, 800.0f, 800.0f, true);
                            } else {
                                this.w = cdaVar.l.C;
                                es7.f(i).a(this, es7.R1);
                                es7.f(i).a(this, es7.S1);
                                imageReceiver.e0(cdaVar.l.C, null, null, "jpg", 1L);
                            }
                        }
                    }
                    z2 = z;
                    u87Var = null;
                    r(z2, bitmap, u87Var);
                }
                u87Var = null;
                bitmap = H;
            }
            z2 = z;
            r(z2, bitmap, u87Var);
        }
    }

    public final boolean f(Dialog dialog) {
        x22 x22Var = this.c;
        if (x22Var == null || dialog != x22Var) {
            return false;
        }
        x22Var.p1.p0(false);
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
                        pl.e3(new pk5(this, intent.getData(), (byte) 9));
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
            x22 x22Var = this.c;
            if (x22Var != null) {
                x22Var.p1.z0(i, intent, this.f);
            }
            this.f = null;
        }
    }

    public final void i() {
        x22 x22Var = this.c;
        if (x22Var != null) {
            x22Var.F0();
        }
    }

    public final void j(int i, String[] strArr, int[] iArr) {
        x22 x22Var = this.c;
        if (x22Var != null) {
            if (i == 17) {
                x22Var.p1.j0(false);
                this.c.p1.n0();
            } else if (i == 4) {
                x22Var.p1.n0();
            }
        }
    }

    public final void k() {
        x22 x22Var = this.c;
        if (x22Var != null) {
            x22Var.G0();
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
                ve4.g(e, true);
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
        wc8 wc8Var = new wc8(i, false, false, null);
        wc8Var.F = this.K;
        wc8Var.Y = new oz3(this, (byte) 12);
        this.a.presentFragment(wc8Var);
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
                    x22 x22Var = this.c;
                    x22Var.Y2 = this.I;
                    x22Var.X0(1, false);
                    this.c.p1.getClass();
                    ChatAttachAlertPhotoLayout.x0();
                    this.c.v0();
                    x22 x22Var2 = this.c;
                    x22Var2.R = onDismissListener;
                    byte b = this.V;
                    if (b != 0) {
                        x22Var2.R0 = new sr5(b, this.M);
                    }
                    this.a.showDialog(x22Var2);
                    return;
                }
                return;
            }
            ly0 i2 = op8.i(eVar2.getParentActivity(), false, 1, null);
            if (i == 1) {
                i2.O = qf6.a0("SetPhotoFor", null, 2131745230, this.M.first_name);
                i2.P = true;
            } else if (i == 2) {
                i2.O = qf6.a0("SuggestPhotoFor", null, 2131744042, this.M.first_name);
                i2.P = true;
            } else {
                i2.O = qf6.M0(2131752080, null);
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
            pr5 pr5Var = new pr5(this, arrayList3, runnable, (byte) 0);
            i2.L = (CharSequence[]) arrayList.toArray(new CharSequence[0]);
            i2.M = iArr;
            i2.K = pr5Var;
            i2.G0 = onDismissListener;
            this.a.showDialog(i2);
            if (z) {
                int i4 = wtb.q7;
                int w0 = wtb.w0(null, i4, false);
                int i5 = wtb.p7;
                i2.s0(arrayList.size() - 1, w0, wtb.w0(null, i5, false));
                int size2 = arrayList.size() - 1;
                if (size2 >= 0 && size2 < i2.v0.size() && (fy0Var = (fy0) i2.v0.get(size2)) != null && fy0Var.getTextView() != null && fy0Var.getImageView() != null) {
                    uub.X(fy0Var.getTextView(), i4, null);
                    uub.s(fy0Var.getImageView(), i5, null, PorterDuff.Mode.MULTIPLY);
                }
            }
        }
    }

    public final void o(String str, String str2, Pair pair, boolean z) {
        ArrayList arrayList = new ArrayList();
        ms6 ms6Var = new ms6(0, str, ((Integer) pair.first).intValue(), false, 0, 0);
        ms6Var.m(pair);
        ms6Var.b = z;
        ms6Var.c = str2;
        arrayList.add(ms6Var);
        PhotoViewer.r0().T1(null, this.a, null);
        PhotoViewer.r0().o1(arrayList, 0, 1, false, new rr5(this, arrayList), null);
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
        ke8 ke8Var = new ke8(0, null, hashMap, arrayList, 1, false, null, this.S);
        ?? obj = new Object();
        obj.d = this;
        obj.b = hashMap;
        obj.c = arrayList;
        ke8Var.t0 = obj;
        ke8Var.k0(1, false);
        ke8Var.q0 = this.b.getInitialSearchString();
        boolean z = this.T;
        e eVar = this.a;
        if (z) {
            eVar.showAsSheet(ke8Var);
        } else {
            eVar.presentFragment(ke8Var);
        }
    }

    public final void r(boolean z, Bitmap bitmap, u87 u87Var) {
        TLRPC.VideoSize videoSize;
        if (bitmap != null) {
            this.O = null;
            this.N = null;
            this.E = null;
            this.y = null;
            if (u87Var == null) {
                videoSize = null;
            } else {
                videoSize = u87Var.s;
            }
            this.P = videoSize;
            this.h = dr5.U(bitmap, 800.0f, 800.0f, 80, 320, 320);
            TLRPC.PhotoSize U = dr5.U(bitmap, 150.0f, 150.0f, 80, 150, 150);
            this.n = U;
            if (U != null) {
                try {
                    qe4.H(this.d);
                    Bitmap decodeFile = BitmapFactory.decodeFile(qe4.L(this.n, null, true, true).getAbsolutePath());
                    this.r = decodeFile;
                    dr5.z().L(new BitmapDrawable(decodeFile), this.n.location.volume_id + "_" + this.n.location.local_id + "@50_50", true);
                } catch (Throwable unused) {
                }
            }
            bitmap.recycle();
            if (this.h != null) {
                ygc.h(this.d).u(false);
                StringBuilder sb = new StringBuilder();
                sb.append(qe4.A(4));
                sb.append("/");
                sb.append(this.h.location.volume_id);
                sb.append("_");
                this.w = ep9.k(sb, this.h.location.local_id, ".jpg");
                if (this.L) {
                    if (u87Var != null && u87Var.r0 != null) {
                        if (this.J && !ah7.s1(this.d).n4.N0.f) {
                            tr5 tr5Var = this.b;
                            if (tr5Var != null) {
                                tr5Var.P(z, true);
                            }
                            tr5 tr5Var2 = this.b;
                            if (tr5Var2 != null) {
                                tr5Var2.V(null, null, 0.0d, null, this.h, this.n, this.s, null);
                                this.b.V(null, null, this.Q, this.y, this.h, this.n, this.s, this.P);
                                b();
                                return;
                            }
                            return;
                        }
                        this.E = u87Var;
                        pkc pkcVar = u87Var.r0;
                        long j = pkcVar.a;
                        if (j < 0) {
                            j = 0;
                        }
                        this.Q = (pkcVar.c - j) / 1000000.0d;
                        pkcVar.Y = false;
                        es7.f(this.d).a(this, es7.a2);
                        es7.f(this.d).a(this, es7.c2);
                        es7.f(this.d).a(this, es7.b2);
                        MediaController.z().j0(u87Var, true, true, false);
                        this.w = null;
                        tr5 tr5Var3 = this.b;
                        if (tr5Var3 != null) {
                            tr5Var3.P(z, true);
                        }
                        this.s = true;
                    } else {
                        tr5 tr5Var4 = this.b;
                        if (tr5Var4 != null) {
                            tr5Var4.P(z, false);
                        }
                        this.s = false;
                    }
                    es7.f(this.d).a(this, es7.U1);
                    es7.f(this.d).a(this, es7.W1);
                    es7.f(this.d).a(this, es7.V1);
                    if (this.w != null) {
                        qe4.H(this.d).j0(false, 16777216, this.w, true);
                    }
                }
                tr5 tr5Var5 = this.b;
                if (tr5Var5 != null) {
                    tr5Var5.V(null, null, 0.0d, null, this.h, this.n, this.s, null);
                }
            }
        }
    }

    public final void s(ms6 ms6Var) {
        Bitmap H;
        String str = ms6Var.h;
        if (str == null) {
            str = ms6Var.I;
        }
        u87 u87Var = null;
        if ((ms6Var.b || ms6Var.s != null) && !ms6Var.d()) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.id = 0;
            tL_message.message = "";
            tL_message.media = new TLRPC.TL_messageMediaEmpty();
            tL_message.action = new TLRPC.TL_messageActionEmpty();
            tL_message.dialog_id = 0L;
            u87 u87Var2 = new u87(ygc.t0, tL_message, false, false);
            TLRPC.Message message = u87Var2.k;
            File A = qe4.A(4);
            message.attachPath = new File(A, mka.p() + "_avatar.mp4").getAbsolutePath();
            u87Var2.r0 = ms6Var.s;
            u87Var2.s = ms6Var.S;
            H = dr5.H(ms6Var.c, null, 800.0f, 800.0f, true);
            u87Var = u87Var2;
        } else {
            H = dr5.H(str, null, 800.0f, 800.0f, true);
        }
        r(false, H, u87Var);
    }
}
