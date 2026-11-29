package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class oc0 extends e {
    public static final int[][] d0 = {new int[]{-11302949, -11562789, -10430789, -11480359}, new int[]{-11229725, -12014137, -10234219, -10819908}, new int[]{-12927610, -11158198, -3355566, -5191850}, new int[]{-8164117, -5281560, -2200166, -2525971}, new int[]{-1287263, -1350281, -1337532, -885148}, new int[]{-1419145, -1936819, -742839, -1014448}, new int[]{-1017772, -1212871, -998847, -1003446}};
    public static final int[][] e0 = {new int[]{-7035984, -9667705}, new int[]{-1334949, -6199504}, new int[]{-1525432, -4686800}, new int[]{-11117215, -12893369}, new int[]{-15000805, -16777216}, new int[]{-10588271, -12496267}, new int[]{-5344541, -7842635}, new int[]{-5278276, -7777898}, new int[]{-4036162, -7650428}, new int[]{-2459992, -5351279}, new int[]{-1678221, -5814951}, new int[]{-9659148, -10720532}, new int[]{-12149549, -13731672}, new int[]{-12350279, -13802877}, new int[]{-10046854, -13404051}, new int[]{-8276302, -11822442}, new int[]{-10760507, -13200754}, new int[]{-10496401, -13525130}, new int[]{-1668548, -2862189}, new int[]{-9706766, -10062345}, new int[]{-3838476, -10456076}, new int[]{-1324753, -11225016}, new int[]{-10046854, -13404051}, new int[]{-3492512, -7569348}, new int[]{-5394320, -9732780}, new int[]{-7039865, -9408414}, new int[]{-5202023, -7373198}, new int[]{-3701922, -6397115}, new int[]{-4427695, -6859449}, new int[]{-7379371, -9944001}};
    public FrameLayout E;
    public float F;
    public boolean G;
    public ValueAnimator H;
    public a I;
    public h11 J;
    public kc0 K;
    public bc1 L;
    public boolean M;
    public ValueAnimator N;
    public float O;
    public final Paint P;
    public int Q;
    public boolean R;
    public r7 S;
    public ac0 T;
    public final sp5 U;
    public boolean V;
    public TextView W;
    public TextView X;
    public final up5 Y;
    public jc0 Z;
    public fc0 a;
    public boolean a0;
    public hc0 b;
    public float b0;
    public int c;
    public ValueAnimator c0;
    public int d;
    public View e;
    public boolean f;
    public boolean h;
    public boolean n;
    public qrb r;
    public CharSequence s;
    public SpannableStringBuilder w;
    public boolean x;
    public c61 y;

    public oc0(up5 up5Var, sp5 sp5Var) {
        super(null);
        this.P = new Paint();
        this.R = true;
        this.a0 = false;
        this.b0 = 0.0f;
        this.Y = up5Var;
        this.U = sp5Var;
    }

    @Override
    public final View createView(Context context) {
        String M0;
        this.hasOwnBackground = true;
        this.actionBar.setBackgroundDrawable(null);
        this.actionBar.setCastShadows(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setOccupyStatusBar(true);
        a aVar = this.actionBar;
        int i = brb.G6;
        asb.l(aVar, 5, i, null);
        asb.l(this.actionBar, 1, i, null);
        asb.l(this.actionBar, 3, brb.i6, null);
        this.actionBar.setBackButtonDrawable(new ge0(false));
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setTitle(nd6.M0(2131746975, null));
        this.actionBar.setActionBarMenuOnItemClick(new dc0(this, (byte) 0));
        this.actionBar.getTitleTextView().setAlpha(0.0f);
        a aVar2 = new a(getParentActivity(), null);
        this.I = aVar2;
        aVar2.setCastShadows(false);
        this.I.setAddToContainer(false);
        this.I.setOccupyStatusBar(true);
        this.I.setClipChildren(false);
        int p = co2.p(-1, 60);
        this.I.I(-1, false);
        this.I.setBackButtonDrawable(new ge0(false));
        this.I.setAllowOverlayTitle(false);
        this.I.H(p, false);
        r6 u = this.I.u();
        u.setClipChildren(false);
        sp5 sp5Var = this.U;
        if (sp5Var != null && sp5Var.c == 2) {
            M0 = nd6.M0(2131744029, null);
        } else {
            M0 = nd6.M0(2131745215, null);
        }
        r7 e = u.e(1, M0);
        this.S = e;
        e.setBackground(brb.f0(p, 3, -1));
        this.I.setActionBarMenuOnItemClick(new dc0(this, (byte) 1));
        this.r = new qrb((byte) 2, getParentActivity(), this);
        ec0 ec0Var = new ec0(this, context);
        ec0Var.setFitsSystemWindows(true);
        asb.h(brb.a7, null, ec0Var);
        this.r.setClipChildren(false);
        this.r.setClipToPadding(false);
        this.r.setPadding(0, hm.m, 0, 0);
        this.r.setOrientation(1);
        qrb qrbVar = this.r;
        fc0 fc0Var = new fc0(this, getParentActivity(), ec0Var);
        this.a = fc0Var;
        qrbVar.addView(fc0Var);
        TextView textView = new TextView(getParentActivity());
        this.X = textView;
        textView.setText(nd6.M0(2131752072, null));
        TextView textView2 = this.X;
        int i2 = brb.y6;
        asb.X(textView2, i2, null);
        this.X.setTextSize(1, 14.0f);
        this.X.setGravity(17);
        this.r.addView(this.X, dve.t(-1, -2, 0, 21, 10, 21, 10));
        gc0 gc0Var = new gc0(this, getParentActivity());
        kc0 kc0Var = new kc0(this, getParentActivity());
        this.K = kc0Var;
        gc0Var.addView(kc0Var);
        this.r.addView(gc0Var, dve.t(-1, 48, 0, 12, 0, 12, 0));
        TextView textView3 = new TextView(getParentActivity());
        this.W = textView3;
        textView3.setText(nd6.M0(2131752064, null));
        asb.X(this.W, i2, null);
        this.W.setTextSize(1, 14.0f);
        this.W.setGravity(17);
        this.r.addView(this.W, dve.t(-1, -2, 0, 21, 18, 21, 10));
        hc0 hc0Var = new hc0(this, this, getParentActivity(), getThemedColor(i));
        this.b = hc0Var;
        hc0Var.S = true;
        hc0Var.setAnimationsEnabled(this.fragmentBeginToShow);
        this.b.setClipChildren(false);
        this.r.addView(this.b, dve.t(-1, -1, 0, 12, 0, 12, 12));
        this.r.setClipChildren(false);
        ec0Var.addView(this.r, dve.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 64.0f));
        View view = new View(getParentActivity());
        this.e = view;
        view.setVisibility(8);
        c61 c61Var = new c61(this.resourceProvider, context, true);
        this.y = c61Var;
        c61Var.f();
        this.y.d.r(false, false);
        byte b = this.Y.W;
        if (b == 1) {
            this.s = nd6.M0(2131745235, null);
        } else if (b == 3) {
            this.s = nd6.M0(2131745232, null);
        } else if (b == 2) {
            this.s = nd6.M0(2131745221, null);
        } else if (sp5Var != null && sp5Var.c == 2) {
            this.s = nd6.M0(2131744029, null);
        } else {
            this.s = nd6.M0(2131745219, null);
        }
        this.s = new SpannableStringBuilder(this.s);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.s);
        spannableStringBuilder.append((CharSequence) " l");
        spannableStringBuilder.setSpan(new do2(2131232248, 0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        this.w = spannableStringBuilder;
        this.x = false;
        this.y.i(this.s, false, true);
        this.y.setOnClickListener(new k1(this, (byte) 15));
        this.E = new FrameLayout(context);
        ec0Var.addView(this.y, dve.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f));
        ec0Var.addView(this.E, dve.d(-1, 80.0f, 80, 8.0f, 16.0f, 8.0f, 64.0f));
        ec0Var.addView(this.actionBar);
        ec0Var.addView(this.I);
        ec0Var.addView(this.e, dve.c(-1.0f, -1));
        bc1 bc1Var = new bc1(ec0Var);
        this.L = bc1Var;
        bc1Var.h = new yb0(this, (byte) 0);
        this.fragmentView = ec0Var;
        return ec0Var;
    }

    public final void h0() {
        ValueAnimator valueAnimator = this.H;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.H.cancel();
            this.H = null;
        }
    }

    public final void i0() {
        if (getParentActivity() == null) {
            return;
        }
        if (this.n) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = nd6.M0(2131746973, null);
            ie ieVar = alertDialog$Builder.a;
            ieVar.U = M0;
            ieVar.S = nd6.M0(2131751338, null);
            alertDialog$Builder.j(nd6.M0(2131747275, null), new zb0(this, (byte) 1));
            alertDialog$Builder.g(nd6.M0(2131752538, null), null);
            showDialog(ieVar);
            ieVar.h();
            return;
        }
        finishFragment();
    }

    @Override
    public final boolean isLightStatusBar() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oc0.isLightStatusBar():boolean");
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return false;
    }

    public final boolean j0() {
        if (aec.h(this.currentAccount).p()) {
            return false;
        }
        fc0 fc0Var = this.a;
        jc0 jc0Var = fc0Var.h;
        if ((jc0Var == null || !jc0Var.b) && !fc0Var.n) {
            return false;
        }
        return true;
    }

    public final void k0() {
        int i;
        File file;
        lq6 lq6Var;
        if (this.a.getImageReceiver() != null && this.a.getImageReceiver().C()) {
            if (j0()) {
                new d41(this.E, this.resourceProvider).Q(2131624211, 36, hm.N2(nd6.M0(2131746762, null), -1, 2, new yb0(this, (byte) 1), null)).j();
                return;
            }
            h11 h11Var = this.J;
            if (h11Var != null) {
                fc0 fc0Var = this.a;
                jc0 jc0Var = fc0Var.h;
                long j = fc0Var.a;
                TLRPC.Document document = fc0Var.b;
                oc0 oc0Var = (oc0) h11Var.c;
                boolean z = ChatAttachAlertPhotoLayout.x1;
                o22 o22Var = ((ChatAttachAlertPhotoLayout) h11Var.b).b;
                HashMap hashMap = ChatAttachAlertPhotoLayout.z1;
                hashMap.clear();
                Bitmap createBitmap = Bitmap.createBitmap(800, 800, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                g35 g35Var = new g35();
                if (jc0Var != null) {
                    i = 0;
                    g35Var.d(jc0Var.c, jc0Var.d, jc0Var.e, jc0Var.f);
                } else {
                    i = 0;
                    int[] iArr = d0[0];
                    g35Var.d(iArr[0], iArr[1], iArr[2], iArr[3]);
                }
                g35Var.b(0.0f, 0.0f, 800.0f, 800.0f);
                canvas.drawRect(0.0f, 0.0f, 800.0f, 800.0f, g35Var.c);
                File z2 = ad4.z(4);
                StringBuilder sb = new StringBuilder();
                byte b = 4;
                sb.append(rha.p());
                sb.append("avatar_background.png");
                File file2 = new File(z2, sb.toString());
                try {
                    file2.createNewFile();
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    createBitmap.compress(Bitmap.CompressFormat.PNG, i, byteArrayOutputStream);
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    fileOutputStream.write(byteArray);
                    fileOutputStream.flush();
                    fileOutputStream.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
                ImageReceiver imageReceiver = fc0Var.getImageReceiver();
                if (imageReceiver.m() != null) {
                    Bitmap p = imageReceiver.m().p();
                    ImageReceiver imageReceiver2 = new ImageReceiver(null);
                    imageReceiver2.f0(p);
                    imageReceiver2.i0(120.0f, 120.0f, 560.0f, 560.0f);
                    imageReceiver2.q0(72);
                    imageReceiver2.h(canvas, null);
                    imageReceiver2.f();
                    p.recycle();
                    file = file2;
                } else {
                    if (imageReceiver.y() != null) {
                        file = file2;
                        imageReceiver.y().I(0, false, true);
                    } else {
                        file = file2;
                    }
                    imageReceiver.i0(120.0f, 120.0f, 560.0f, 560.0f);
                    imageReceiver.q0(72);
                    imageReceiver.h(canvas, null);
                }
                File file3 = new File(ad4.z(4), rha.p() + "avatar_background.png");
                try {
                    file3.createNewFile();
                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                    createBitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream2);
                    byte[] byteArray2 = byteArrayOutputStream2.toByteArray();
                    FileOutputStream fileOutputStream2 = new FileOutputStream(file3);
                    fileOutputStream2.write(byteArray2);
                    fileOutputStream2.flush();
                    fileOutputStream2.close();
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
                if (fc0Var.getImageReceiver().m() == null && fc0Var.getImageReceiver().y() == null) {
                    lq6Var = new lq6(0, file3.getPath(), 0, false, 0, 0);
                } else {
                    lq6Var = new lq6(0, file.getPath(), 0, false, 0, 0);
                    lq6Var.c = file3.getPath();
                    if (fc0Var.a != 0) {
                        TLRPC.TL_videoSizeEmojiMarkup tL_videoSizeEmojiMarkup = new TLRPC.TL_videoSizeEmojiMarkup();
                        tL_videoSizeEmojiMarkup.emoji_id = fc0Var.a;
                        tL_videoSizeEmojiMarkup.background_colors.add(Integer.valueOf(fc0Var.h.c));
                        int i2 = fc0Var.h.d;
                        if (i2 != 0) {
                            tL_videoSizeEmojiMarkup.background_colors.add(Integer.valueOf(i2));
                        }
                        int i3 = fc0Var.h.e;
                        if (i3 != 0) {
                            tL_videoSizeEmojiMarkup.background_colors.add(Integer.valueOf(i3));
                        }
                        int i4 = fc0Var.h.f;
                        if (i4 != 0) {
                            tL_videoSizeEmojiMarkup.background_colors.add(Integer.valueOf(i4));
                        }
                        lq6Var.S = tL_videoSizeEmojiMarkup;
                    } else if (fc0Var.b != null) {
                        TLRPC.TL_videoSizeStickerMarkup tL_videoSizeStickerMarkup = new TLRPC.TL_videoSizeStickerMarkup();
                        TLRPC.Document document2 = fc0Var.b;
                        tL_videoSizeStickerMarkup.sticker_id = document2.id;
                        tL_videoSizeStickerMarkup.stickerset = s67.i1(document2);
                        tL_videoSizeStickerMarkup.background_colors.add(Integer.valueOf(fc0Var.h.c));
                        int i5 = fc0Var.h.d;
                        if (i5 != 0) {
                            tL_videoSizeStickerMarkup.background_colors.add(Integer.valueOf(i5));
                        }
                        int i6 = fc0Var.h.e;
                        if (i6 != 0) {
                            tL_videoSizeStickerMarkup.background_colors.add(Integer.valueOf(i6));
                        }
                        int i7 = fc0Var.h.f;
                        if (i7 != 0) {
                            tL_videoSizeStickerMarkup.background_colors.add(Integer.valueOf(i7));
                        }
                        lq6Var.S = tL_videoSizeStickerMarkup;
                    }
                    qhc qhcVar = new qhc();
                    lq6Var.s = qhcVar;
                    qhcVar.o = file.getPath();
                    qhc qhcVar2 = lq6Var.s;
                    qhcVar2.k = 800;
                    qhcVar2.l = 800;
                    qhcVar2.h = 800;
                    qhcVar2.i = 800;
                    qhcVar2.I = true;
                    qhcVar2.m = -1;
                    qhcVar2.t = true;
                    qhcVar2.a = 0L;
                    qhcVar2.d = 0.0f;
                    qhcVar2.b = fc0Var.getDuration();
                    qhc qhcVar3 = lq6Var.s;
                    qhcVar3.n = 30;
                    qhcVar3.c = 0L;
                    long j2 = qhcVar3.b;
                    qhcVar3.q = (int) ((((float) j2) / 1000.0f) * 115200.0f);
                    qhcVar3.r = j2;
                    ohc ohcVar = new ohc();
                    ohcVar.a = (byte) 0;
                    if (document == null) {
                        document = wm.e(aec.t0, j);
                    }
                    if (document != null) {
                        ohcVar.q = 560;
                        ohcVar.r = 560;
                        ohcVar.f = 0.7f;
                        ohcVar.g = 0.7f;
                        ohcVar.c = 0.15f;
                        ohcVar.d = 0.15f;
                        ohcVar.B = document;
                        ohcVar.C = null;
                        ad4.G(aec.t0);
                        ohcVar.j = ad4.J(document, null, true, true).getAbsolutePath();
                        ohcVar.s = 0.13f;
                        if (s67.K2(document, true) || s67.N4(document)) {
                            boolean K2 = s67.K2(document, true);
                            byte b2 = ohcVar.b;
                            if (K2) {
                                b = 1;
                            }
                            ohcVar.b = (byte) (b2 | b);
                        }
                        if (s67.B4(document)) {
                            ohcVar.l = -1;
                            ohcVar.b = (byte) (ohcVar.b | 8);
                        }
                        lq6Var.s.G = new ArrayList();
                        lq6Var.s.G.add(ohcVar);
                    }
                }
                hashMap.put(-1, lq6Var);
                ChatAttachAlertPhotoLayout.A1.add(-1);
                o22Var.W3.H0(7, true, false, 0, 0, 0L, o22Var.b1(), false, 0L);
                if (!oc0Var.R) {
                    e eVar = o22Var.Z1;
                    if (eVar != null) {
                        eVar.removeSelfFromStack();
                    }
                    oc0Var.finishFragment();
                }
            }
            if (this.R) {
                finishFragment();
            }
        }
    }

    public final void l0(boolean z, boolean z2, boolean z3) {
        float f;
        if (this.V) {
            return;
        }
        h0();
        float f2 = this.F;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.H = ValueAnimator.ofFloat(f2, f);
        if (z2) {
            this.a.x = this.F;
            op7.e().k(op7.u4, new Object[0]);
        }
        this.H.addUpdateListener(new d30((byte) 1, this, z2));
        this.H.addListener(new y5(this, z, z2, (byte) 2));
        ValueAnimator valueAnimator = this.H;
        if (z3) {
            valueAnimator.setInterpolator(r53.h);
            this.H.setDuration(350L);
            this.H.setStartDelay(150L);
        } else {
            valueAnimator.setInterpolator(r53.f);
            this.H.setDuration(250L);
        }
        this.H.start();
    }

    public final void m0(boolean z, long j, TLRPC.Document document) {
        fc0 fc0Var = this.a;
        fc0Var.a = j;
        fc0Var.b = document;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        mc0 mc0Var = fc0Var.c;
        if (i == 0) {
            mc0Var.setAnimatedEmojiDrawable(null);
            this.a.c.getImageReceiver().Z(ep5.b(document), "100_100", null, null, sq3.f(document, brb.m6, 0.2f, null), 0L, "tgs", document, 0);
        } else {
            mc0Var.setAnimatedEmojiDrawable(new wm(14, this.currentAccount, j));
            this.a.c.getImageReceiver().f();
        }
        if (this.a.getImageReceiver() != null && this.a.getImageReceiver().m() != null) {
            this.a.getImageReceiver().m().y(0L, true, false);
        }
        if (this.a.getImageReceiver() != null && this.a.getImageReceiver().y() != null) {
            this.a.getImageReceiver().y().I(0, false, true);
        }
        this.n = true;
        s0();
    }

    public final void n0(boolean z, float f) {
        boolean z2;
        this.F = f;
        float f2 = ((this.d - this.c) - hm.m) * f;
        if (this.O == 0.0f) {
            this.r.setTranslationY(f2);
            this.y.setTranslationY(f2);
        }
        this.a.setTranslationY(((-(this.d - this.c)) / 2.0f) * f);
        this.fragmentView.invalidate();
        if (z) {
            fc0 fc0Var = this.a;
            if (f > 0.5f) {
                z2 = true;
            } else {
                z2 = false;
            }
            fc0Var.setExpanded(z2);
        }
    }

    public final void o0(float f) {
        if (this.b0 != f) {
            this.b0 = f;
            int f2 = co2.f(f, -16777216, -1);
            int p = co2.p(f2, 60);
            this.I.I(f2, false);
            this.S.setBackground(brb.f0(p, 3, -1));
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (this.n) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = nd6.M0(2131746973, null);
                ie ieVar = alertDialog$Builder.a;
                ieVar.U = M0;
                ieVar.S = nd6.M0(2131751338, null);
                alertDialog$Builder.j(nd6.M0(2131747275, null), new zb0(this, (byte) 0));
                alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                showDialog(ieVar);
                ieVar.h();
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final void onResume() {
        super.onResume();
        hm.V2(getParentActivity(), getClassGuid());
    }

    public final void p0(long j) {
        fc0 fc0Var = this.a;
        if (fc0Var == 0) {
            return;
        }
        ?? obj = new Object();
        int[] iArr = d0[0];
        obj.c = iArr[0];
        obj.d = iArr[1];
        obj.e = iArr[2];
        obj.f = iArr[3];
        fc0Var.b(obj, false);
        s0();
        fc0 fc0Var2 = this.a;
        fc0Var2.a = j;
        fc0Var2.c.setAnimatedEmojiDrawable(new wm(14, this.currentAccount, j));
        this.K.B1(obj);
        this.b.setForUser(false);
    }

    public final void q0(qc0 qc0Var) {
        jc0 backgroundGradient = qc0Var.getBackgroundGradient();
        fc0 fc0Var = this.a;
        if (fc0Var == null) {
            return;
        }
        fc0Var.b(backgroundGradient, false);
        s0();
        if (qc0Var.getAnimatedEmoji() != null) {
            long h = qc0Var.getAnimatedEmoji().h();
            fc0 fc0Var2 = this.a;
            fc0Var2.a = h;
            fc0Var2.c.setAnimatedEmojiDrawable(new wm(14, this.currentAccount, h));
        }
        this.K.B1(backgroundGradient);
        this.b.setForUser(false);
    }

    public final void r0(TLRPC.VideoSize videoSize) {
        int i;
        int i2;
        int i3;
        ?? obj = new Object();
        obj.c = co2.p(videoSize.background_colors.get(0).intValue(), 255);
        if (videoSize.background_colors.size() > 1) {
            i = co2.p(videoSize.background_colors.get(1).intValue(), 255);
        } else {
            i = 0;
        }
        obj.d = i;
        if (videoSize.background_colors.size() > 2) {
            i2 = co2.p(videoSize.background_colors.get(2).intValue(), 255);
        } else {
            i2 = 0;
        }
        obj.e = i2;
        if (videoSize.background_colors.size() > 3) {
            i3 = co2.p(videoSize.background_colors.get(3).intValue(), 255);
        } else {
            i3 = 0;
        }
        obj.f = i3;
        this.a.b(obj, false);
        s0();
        TLRPC.Document document = null;
        if (videoSize instanceof TLRPC.TL_videoSizeEmojiMarkup) {
            m0(false, ((TLRPC.TL_videoSizeEmojiMarkup) videoSize).emoji_id, null);
        } else {
            TLRPC.TL_videoSizeStickerMarkup tL_videoSizeStickerMarkup = new TLRPC.TL_videoSizeStickerMarkup();
            TLRPC.TL_messages_stickerSet n0 = iu6.d0(this.currentAccount).n0(tL_videoSizeStickerMarkup.stickerset, false);
            if (n0 != null) {
                for (int i4 = 0; i4 < n0.documents.size(); i4++) {
                    if (n0.documents.get(i4).id == tL_videoSizeStickerMarkup.sticker_id) {
                        document = n0.documents.get(i4);
                    }
                }
            }
            m0(false, 0L, document);
        }
        this.K.B1(obj);
        this.b.setForUser(true);
    }

    public final void s0() {
        CharSequence charSequence;
        boolean j0 = j0();
        if (this.x != j0) {
            c61 c61Var = this.y;
            this.x = j0;
            if (j0) {
                charSequence = this.w;
            } else {
                charSequence = this.s;
            }
            c61Var.i(charSequence, true, true);
        }
    }
}
