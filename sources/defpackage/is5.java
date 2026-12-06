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
public final class is5 implements ut7 {
    public k97 E;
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
    public hs5 b;
    public b32 c;
    public String f;
    public TLRPC.PhotoSize h;
    public TLRPC.PhotoSize n;
    public Bitmap r;
    public boolean s;
    public String w;
    public String x;
    public String y;
    public final int d = uic.t0;
    public boolean H = true;
    public boolean K = true;
    public boolean L = true;
    public final ImageReceiver e = new ImageReceiver(null);

    public is5(int i, boolean z, boolean z2) {
        this.R = z;
        this.J = z2;
        this.W = i;
    }

    public final void a() {
        this.U = true;
        String str = this.w;
        int i = this.d;
        if (str != null) {
            df4.H(i).b(this.w, false);
        }
        if (this.x != null) {
            df4.H(i).b(this.x, false);
        }
        hs5 hs5Var = this.b;
        if (hs5Var != null) {
            hs5Var.U();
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
        bh0 bh0Var;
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
                hs5 hs5Var = this.b;
                if (hs5Var != null && hs5Var.y()) {
                    hs5 hs5Var2 = this.b;
                    Objects.requireNonNull(hs5Var2);
                    bh0Var = new bh0(hs5Var2, (byte) 3);
                } else {
                    bh0Var = null;
                }
                b32Var2.Z1 = b;
                b32Var2.a2 = bh0Var;
                b32Var2.b2 = false;
                p22 p22Var = b32Var2.H1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = b32Var2.p1;
                if (p22Var == null || p22Var == chatAttachAlertPhotoLayout) {
                    b32Var2.B2.setVisibility(8);
                }
                byte b2 = b32Var2.Z1;
                iy0 iy0Var = b32Var2.v2;
                if (b2 == 2) {
                    iy0Var.setText(fg6.M0(2131752079, null));
                } else {
                    iy0Var.setText(fg6.M0(2131752081, null));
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
                b32Var.d3 = new es5(this);
                b32Var.V0 = this;
            }
            iy0 iy0Var2 = b32Var.v2;
            byte b3 = this.V;
            if (b3 == 1) {
                iy0Var2.setText(fg6.a0("SetPhotoFor", null, 2131745191, this.M.first_name));
            } else if (b3 == 2) {
                iy0Var2.setText(fg6.a0("SuggestPhotoFor", null, 2131744001, this.M.first_name));
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        hs5 hs5Var;
        e eVar;
        String str;
        int i3 = yt7.Y1;
        int i4 = yt7.X1;
        int i5 = this.d;
        int i6 = yt7.W1;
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
                    hs5 hs5Var2 = this.b;
                    this.X = min;
                    hs5Var2.I(min);
                    return;
                }
                return;
            }
            int i7 = yt7.U1;
            int i8 = yt7.T1;
            int i9 = yt7.b2;
            int i10 = yt7.a2;
            if (i != i10 && i != i9 && i != i8 && i != i7) {
                int i11 = yt7.e2;
                int i12 = yt7.d2;
                int i13 = yt7.c2;
                if (i == i11) {
                    if (((k97) objArr[0]) == this.E && this.a != null) {
                        yt7.f(i5).n(this, i13);
                        yt7.f(i5).n(this, i11);
                        yt7.f(i5).n(this, i12);
                        b();
                        return;
                    }
                    return;
                } else if (i == i12) {
                    if (((k97) objArr[0]) == this.E && this.a != null) {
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
                            Bitmap r = vea.r(str3, (long) (longValue3 * 1000.0d), null, true);
                            if (r != null) {
                                df4.H(i5);
                                File L = df4.L(this.n, null, true, true);
                                if (L != null) {
                                    if (j21.a) {
                                        if4.d("delete file " + L);
                                    }
                                    L.delete();
                                }
                                df4.H(i5);
                                File L2 = df4.L(this.h, null, true, true);
                                if (L2 != null) {
                                    if (j21.a) {
                                        if4.d("delete file " + L2);
                                    }
                                    L2.delete();
                                }
                                this.h = rr5.U(r, 800.0f, 800.0f, 80, 320, 320);
                                TLRPC.PhotoSize U = rr5.U(r, 150.0f, 150.0f, 80, 150, 150);
                                this.n = U;
                                if (U != null) {
                                    try {
                                        df4.H(i5);
                                        Bitmap decodeFile = BitmapFactory.decodeFile(df4.L(this.n, null, true, true).getAbsolutePath());
                                        rr5.z().L(new BitmapDrawable(decodeFile), this.n.location.volume_id + "_" + this.n.location.local_id + "@50_50", true);
                                    } catch (Throwable unused) {
                                    }
                                }
                            }
                            yt7.f(i5).n(this, i13);
                            yt7.f(i5).n(this, i11);
                            yt7.f(i5).n(this, i12);
                            this.y = str3;
                            this.x = str3;
                            this.E = null;
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == i13 && ((k97) objArr[0]) == this.E && (eVar = this.a) != null) {
                    this.x = (String) objArr[1];
                    eVar.getFileLoader().i0(this.x, false, false, (int) this.E.r0.q, 33554432, false);
                    return;
                } else {
                    return;
                }
            }
            this.X = 1.0f;
            if (((String) objArr[0]).equals(this.w)) {
                yt7.f(i5).n(this, i10);
                yt7.f(i5).n(this, i9);
                yt7.f(i5).n(this, i8);
                yt7.f(i5).n(this, i7);
                this.w = null;
                if (i != i10 && i != i8) {
                    this.e.g0(null);
                    hs5 hs5Var3 = this.b;
                    if (hs5Var3 != null) {
                        hs5Var3.U();
                        return;
                    }
                    return;
                }
                r(false, rr5.H(this.F, null, 800.0f, 800.0f, true), null);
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
            yt7.f(i5).n(this, i6);
            yt7.f(i5).n(this, i3);
            yt7.f(i5).n(this, i4);
            if (i == i6 && (hs5Var = this.b) != null) {
                hs5Var.V(this.N, this.O, this.Q, this.y, this.h, this.n, this.s, this.P);
            }
            b();
        }
    }

    public final void e(ArrayList arrayList, boolean z) {
        k97 k97Var;
        boolean z2;
        Bitmap H;
        if (!arrayList.isEmpty()) {
            uea ueaVar = (uea) arrayList.get(0);
            Bitmap bitmap = null;
            if ((ueaVar.o || ueaVar.k != null) && !ueaVar.p) {
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.id = 0;
                tL_message.message = "";
                tL_message.media = new TLRPC.TL_messageMediaEmpty();
                tL_message.action = new TLRPC.TL_messageActionEmpty();
                tL_message.dialog_id = 0L;
                k97Var = new k97(uic.t0, tL_message, false, false);
                k97Var.k.attachPath = new File(df4.A(4), fma.p() + "_avatar.mp4").getAbsolutePath();
                k97Var.r0 = ueaVar.k;
                k97Var.s = ueaVar.v;
                bitmap = rr5.H(ueaVar.e, null, 800.0f, 800.0f, true);
            } else {
                String str = ueaVar.c;
                if (str != null) {
                    H = rr5.H(str, null, 800.0f, 800.0f, true);
                } else {
                    gt6 gt6Var = ueaVar.l;
                    if (gt6Var != null) {
                        TLRPC.Photo photo = gt6Var.K;
                        ImageReceiver imageReceiver = this.e;
                        int i = this.d;
                        if (photo != null) {
                            TLRPC.PhotoSize x = df4.x(photo.sizes, ul.Z0(false), false, null, false);
                            if (x != null) {
                                df4.H(i);
                                File L = df4.L(x, null, true, true);
                                this.F = L.getAbsolutePath();
                                if (!L.exists()) {
                                    df4.H(i);
                                    L = df4.L(x, null, false, true);
                                    if (!L.exists()) {
                                        L = null;
                                    }
                                }
                                if (L != null) {
                                    H = rr5.H(L.getAbsolutePath(), null, 800.0f, 800.0f, true);
                                } else {
                                    yt7.f(i).a(this, yt7.a2);
                                    yt7.f(i).a(this, yt7.b2);
                                    this.w = df4.s(null, x.location);
                                    imageReceiver.d0(sr5.i(x, ueaVar.l.K), null, null, "jpg", null, 1);
                                }
                            }
                            H = null;
                        } else if (gt6Var.C != null) {
                            File file = new File(df4.A(4), Utilities.a(ueaVar.l.C) + "." + rr5.x(ueaVar.l.C, "jpg"));
                            this.F = file.getAbsolutePath();
                            if (file.exists() && file.length() != 0) {
                                H = rr5.H(file.getAbsolutePath(), null, 800.0f, 800.0f, true);
                            } else {
                                this.w = ueaVar.l.C;
                                yt7.f(i).a(this, yt7.T1);
                                yt7.f(i).a(this, yt7.U1);
                                imageReceiver.e0(ueaVar.l.C, null, null, "jpg", 1L);
                            }
                        }
                    }
                    z2 = z;
                    k97Var = null;
                    r(z2, bitmap, k97Var);
                }
                k97Var = null;
                bitmap = H;
            }
            z2 = z;
            r(z2, bitmap, k97Var);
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
                    o(this.f, null, ul.O0(this.f), false);
                    ul.e(this.f);
                    this.f = null;
                    return;
                } else if (i == 14) {
                    if (intent != null && intent.getData() != null) {
                        ul.e3(new uh5(this, intent.getData(), (byte) 11));
                        return;
                    }
                    return;
                } else if (i == 15) {
                    p(this.f, null, true);
                    ul.e(this.f);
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
                File r0 = ul.r0(null, false);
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
                if4.g(e, true);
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
        le8 le8Var = new le8(i, false, false, null);
        le8Var.F = this.K;
        le8Var.Y = new ad3(this, (byte) 15);
        this.a.presentFragment(le8Var);
    }

    public final void n(boolean z, Runnable runnable, DialogInterface.OnDismissListener onDismissListener, int i) {
        ky0 ky0Var;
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
                        b32Var2.R0 = new gs5(b, this.M);
                    }
                    this.a.showDialog(b32Var2);
                    return;
                }
                return;
            }
            qy0 i2 = er8.i(eVar2.getParentActivity(), false, 1, null);
            if (i == 1) {
                i2.O = fg6.a0("SetPhotoFor", null, 2131745191, this.M.first_name);
                i2.P = true;
            } else if (i == 2) {
                i2.O = fg6.a0("SuggestPhotoFor", null, 2131744001, this.M.first_name);
                i2.P = true;
            } else {
                i2.O = fg6.M0(2131752081, null);
                i2.P = true;
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            f10.s(null, 2131752071, arrayList, 2131232094, arrayList2);
            arrayList3.add(0);
            if (this.R) {
                f10.s(null, 2131752078, arrayList, 2131232426, arrayList2);
                arrayList3.add(4);
            }
            f10.s(null, 2131752086, arrayList, 2131232300, arrayList2);
            arrayList3.add(1);
            if (this.K) {
                f10.s(null, 2131752084, arrayList, 2131232362, arrayList2);
                arrayList3.add(2);
            }
            if (z) {
                f10.s(null, 2131751472, arrayList, 2131232116, arrayList2);
                arrayList3.add(3);
            }
            int[] iArr = new int[arrayList2.size()];
            int size = arrayList2.size();
            for (int i3 = 0; i3 < size; i3++) {
                iArr[i3] = ((Integer) arrayList2.get(i3)).intValue();
            }
            ds5 ds5Var = new ds5(this, arrayList3, runnable, (byte) 0);
            i2.L = (CharSequence[]) arrayList.toArray(new CharSequence[0]);
            i2.M = iArr;
            i2.K = ds5Var;
            i2.G0 = onDismissListener;
            ArrayList arrayList4 = i2.v0;
            this.a.showDialog(i2);
            if (z) {
                int i4 = svb.q7;
                int x0 = svb.x0(null, i4, false);
                int i5 = svb.p7;
                i2.s0(arrayList.size() - 1, x0, svb.x0(null, i5, false));
                int size2 = arrayList.size() - 1;
                if (size2 >= 0 && size2 < arrayList4.size() && (ky0Var = (ky0) arrayList4.get(size2)) != null && ky0Var.getTextView() != null && ky0Var.getImageView() != null) {
                    qwb.X(ky0Var.getTextView(), i4, null);
                    qwb.s(ky0Var.getImageView(), i5, null, PorterDuff.Mode.MULTIPLY);
                }
            }
        }
    }

    public final void o(String str, String str2, Pair pair, boolean z) {
        ArrayList arrayList = new ArrayList();
        ct6 ct6Var = new ct6(0, str, ((Integer) pair.first).intValue(), false, 0, 0);
        ct6Var.m(pair);
        ct6Var.b = z;
        ct6Var.c = str2;
        arrayList.add(ct6Var);
        PhotoViewer.r0().T1(null, this.a, null);
        PhotoViewer.r0().o1(arrayList, 0, 1, false, new fs5(this, arrayList), null);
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
        zf8 zf8Var = new zf8(0, null, hashMap, arrayList, 1, false, null, this.S);
        ?? obj = new Object();
        obj.d = this;
        obj.b = hashMap;
        obj.c = arrayList;
        zf8Var.t0 = obj;
        zf8Var.k0(1, false);
        zf8Var.q0 = this.b.getInitialSearchString();
        boolean z = this.T;
        e eVar = this.a;
        if (z) {
            eVar.showAsSheet(zf8Var);
        } else {
            eVar.presentFragment(zf8Var);
        }
    }

    public final void r(boolean z, Bitmap bitmap, k97 k97Var) {
        TLRPC.VideoSize videoSize;
        if (bitmap != null) {
            this.O = null;
            this.N = null;
            this.E = null;
            this.y = null;
            if (k97Var == null) {
                videoSize = null;
            } else {
                videoSize = k97Var.s;
            }
            this.P = videoSize;
            this.h = rr5.U(bitmap, 800.0f, 800.0f, 80, 320, 320);
            TLRPC.PhotoSize U = rr5.U(bitmap, 150.0f, 150.0f, 80, 150, 150);
            this.n = U;
            if (U != null) {
                try {
                    df4.H(this.d);
                    Bitmap decodeFile = BitmapFactory.decodeFile(df4.L(this.n, null, true, true).getAbsolutePath());
                    this.r = decodeFile;
                    rr5.z().L(new BitmapDrawable(decodeFile), this.n.location.volume_id + "_" + this.n.location.local_id + "@50_50", true);
                } catch (Throwable unused) {
                }
            }
            bitmap.recycle();
            if (this.h != null) {
                uic.h(this.d).u(false);
                StringBuilder sb = new StringBuilder();
                sb.append(df4.A(4));
                sb.append("/");
                sb.append(this.h.location.volume_id);
                sb.append("_");
                this.w = to9.l(sb, this.h.location.local_id, ".jpg");
                if (this.L) {
                    if (k97Var != null && k97Var.r0 != null) {
                        if (this.J && !qh7.s1(this.d).n4.O0.f) {
                            hs5 hs5Var = this.b;
                            if (hs5Var != null) {
                                hs5Var.P(z, true);
                            }
                            hs5 hs5Var2 = this.b;
                            if (hs5Var2 != null) {
                                hs5Var2.V(null, null, 0.0d, null, this.h, this.n, this.s, null);
                                this.b.V(null, null, this.Q, this.y, this.h, this.n, this.s, this.P);
                                b();
                                return;
                            }
                            return;
                        }
                        this.E = k97Var;
                        lmc lmcVar = k97Var.r0;
                        long j = lmcVar.a;
                        if (j < 0) {
                            j = 0;
                        }
                        this.Q = (lmcVar.c - j) / 1000000.0d;
                        lmcVar.Y = false;
                        yt7.f(this.d).a(this, yt7.c2);
                        yt7.f(this.d).a(this, yt7.e2);
                        yt7.f(this.d).a(this, yt7.d2);
                        MediaController.z().j0(k97Var, true, true, false);
                        this.w = null;
                        hs5 hs5Var3 = this.b;
                        if (hs5Var3 != null) {
                            hs5Var3.P(z, true);
                        }
                        this.s = true;
                    } else {
                        hs5 hs5Var4 = this.b;
                        if (hs5Var4 != null) {
                            hs5Var4.P(z, false);
                        }
                        this.s = false;
                    }
                    yt7.f(this.d).a(this, yt7.W1);
                    yt7.f(this.d).a(this, yt7.Y1);
                    yt7.f(this.d).a(this, yt7.X1);
                    if (this.w != null) {
                        df4.H(this.d).j0(false, 16777216, this.w, true);
                    }
                }
                hs5 hs5Var5 = this.b;
                if (hs5Var5 != null) {
                    hs5Var5.V(null, null, 0.0d, null, this.h, this.n, this.s, null);
                }
            }
        }
    }

    public final void s(ct6 ct6Var) {
        Bitmap H;
        String str = ct6Var.h;
        if (str == null) {
            str = ct6Var.I;
        }
        k97 k97Var = null;
        if ((ct6Var.b || ct6Var.s != null) && !ct6Var.d()) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.id = 0;
            tL_message.message = "";
            tL_message.media = new TLRPC.TL_messageMediaEmpty();
            tL_message.action = new TLRPC.TL_messageActionEmpty();
            tL_message.dialog_id = 0L;
            k97 k97Var2 = new k97(uic.t0, tL_message, false, false);
            TLRPC.Message message = k97Var2.k;
            File A = df4.A(4);
            message.attachPath = new File(A, fma.p() + "_avatar.mp4").getAbsolutePath();
            k97Var2.r0 = ct6Var.s;
            k97Var2.s = ct6Var.S;
            H = rr5.H(ct6Var.c, null, 800.0f, 800.0f, true);
            k97Var = k97Var2;
        } else {
            H = rr5.H(str, null, 800.0f, 800.0f, true);
        }
        r(false, H, k97Var);
    }
}
