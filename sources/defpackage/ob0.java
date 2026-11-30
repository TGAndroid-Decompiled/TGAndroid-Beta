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
public final class ob0 extends e {
    public static final int[][] d0 = {new int[]{-11302949, -11562789, -10430789, -11480359}, new int[]{-11229725, -12014137, -10234219, -10819908}, new int[]{-12927610, -11158198, -3355566, -5191850}, new int[]{-8164117, -5281560, -2200166, -2525971}, new int[]{-1287263, -1350281, -1337532, -885148}, new int[]{-1419145, -1936819, -742839, -1014448}, new int[]{-1017772, -1212871, -998847, -1003446}};
    public static final int[][] e0 = {new int[]{-7035984, -9667705}, new int[]{-1334949, -6199504}, new int[]{-1525432, -4686800}, new int[]{-11117215, -12893369}, new int[]{-15000805, -16777216}, new int[]{-10588271, -12496267}, new int[]{-5344541, -7842635}, new int[]{-5278276, -7777898}, new int[]{-4036162, -7650428}, new int[]{-2459992, -5351279}, new int[]{-1678221, -5814951}, new int[]{-9659148, -10720532}, new int[]{-12149549, -13731672}, new int[]{-12350279, -13802877}, new int[]{-10046854, -13404051}, new int[]{-8276302, -11822442}, new int[]{-10760507, -13200754}, new int[]{-10496401, -13525130}, new int[]{-1668548, -2862189}, new int[]{-9706766, -10062345}, new int[]{-3838476, -10456076}, new int[]{-1324753, -11225016}, new int[]{-10046854, -13404051}, new int[]{-3492512, -7569348}, new int[]{-5394320, -9732780}, new int[]{-7039865, -9408414}, new int[]{-5202023, -7373198}, new int[]{-3701922, -6397115}, new int[]{-4427695, -6859449}, new int[]{-7379371, -9944001}};
    public FrameLayout E;
    public float F;
    public boolean G;
    public ValueAnimator H;
    public a I;
    public i01 J;
    public kb0 K;
    public bb1 L;
    public boolean M;
    public ValueAnimator N;
    public float O;
    public final Paint P;
    public int Q;
    public boolean R;
    public r7 S;
    public ab0 T;
    public final wo5 U;
    public boolean V;
    public TextView W;
    public TextView X;
    public final yo5 Y;
    public jb0 Z;
    public fb0 a;
    public boolean a0;
    public hb0 b;
    public float b0;
    public int c;
    public ValueAnimator c0;
    public int d;
    public View e;
    public boolean f;
    public boolean h;
    public boolean n;
    public drb r;
    public CharSequence s;
    public SpannableStringBuilder w;
    public boolean x;
    public d51 y;

    public ob0(yo5 yo5Var, wo5 wo5Var) {
        super(null);
        this.P = new Paint();
        this.R = true;
        this.a0 = false;
        this.b0 = 0.0f;
        this.Y = yo5Var;
        this.U = wo5Var;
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
        int i = pqb.G6;
        nrb.l(aVar, 5, i, null);
        nrb.l(this.actionBar, 1, i, null);
        nrb.l(this.actionBar, 3, pqb.i6, null);
        this.actionBar.setBackButtonDrawable(new gd0(false));
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setTitle(sc6.M0(2131746999, null));
        this.actionBar.setActionBarMenuOnItemClick(new db0(this, (byte) 0));
        this.actionBar.getTitleTextView().setAlpha(0.0f);
        a aVar2 = new a(getParentActivity(), null);
        this.I = aVar2;
        aVar2.setCastShadows(false);
        this.I.setAddToContainer(false);
        this.I.setOccupyStatusBar(true);
        this.I.setClipChildren(false);
        int o = en2.o(-1, 60);
        this.I.H(-1, false);
        this.I.setBackButtonDrawable(new gd0(false));
        this.I.setAllowOverlayTitle(false);
        this.I.G(o, false);
        r6 u = this.I.u();
        u.setClipChildren(false);
        wo5 wo5Var = this.U;
        if (wo5Var != null && wo5Var.c == 2) {
            M0 = sc6.M0(2131744053, null);
        } else {
            M0 = sc6.M0(2131745239, null);
        }
        r7 e = u.e(1, M0);
        this.S = e;
        e.setBackground(pqb.f0(o, 3, -1));
        this.I.setActionBarMenuOnItemClick(new db0(this, (byte) 1));
        this.r = new drb((byte) 2, getParentActivity(), this);
        eb0 eb0Var = new eb0(this, context);
        eb0Var.setFitsSystemWindows(true);
        nrb.h(pqb.a7, null, eb0Var);
        this.r.setClipChildren(false);
        this.r.setClipToPadding(false);
        this.r.setPadding(0, gl.m, 0, 0);
        this.r.setOrientation(1);
        drb drbVar = this.r;
        fb0 fb0Var = new fb0(this, getParentActivity(), eb0Var);
        this.a = fb0Var;
        drbVar.addView(fb0Var);
        TextView textView = new TextView(getParentActivity());
        this.X = textView;
        textView.setText(sc6.M0(2131752096, null));
        TextView textView2 = this.X;
        int i2 = pqb.y6;
        nrb.X(textView2, i2, null);
        this.X.setTextSize(1, 14.0f);
        this.X.setGravity(17);
        this.r.addView(this.X, que.t(-1, -2, 0, 21, 10, 21, 10));
        gb0 gb0Var = new gb0(this, getParentActivity());
        kb0 kb0Var = new kb0(this, getParentActivity());
        this.K = kb0Var;
        gb0Var.addView(kb0Var);
        this.r.addView(gb0Var, que.t(-1, 48, 0, 12, 0, 12, 0));
        TextView textView3 = new TextView(getParentActivity());
        this.W = textView3;
        textView3.setText(sc6.M0(2131752088, null));
        nrb.X(this.W, i2, null);
        this.W.setTextSize(1, 14.0f);
        this.W.setGravity(17);
        this.r.addView(this.W, que.t(-1, -2, 0, 21, 18, 21, 10));
        hb0 hb0Var = new hb0(this, this, getParentActivity(), getThemedColor(i));
        this.b = hb0Var;
        hb0Var.S = true;
        hb0Var.setAnimationsEnabled(this.fragmentBeginToShow);
        this.b.setClipChildren(false);
        this.r.addView(this.b, que.t(-1, -1, 0, 12, 0, 12, 12));
        this.r.setClipChildren(false);
        eb0Var.addView(this.r, que.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 64.0f));
        View view = new View(getParentActivity());
        this.e = view;
        view.setVisibility(8);
        d51 d51Var = new d51(this.resourceProvider, context, true);
        this.y = d51Var;
        d51Var.f();
        this.y.d.r(false, false);
        byte b = this.Y.W;
        if (b == 1) {
            this.s = sc6.M0(2131745259, null);
        } else if (b == 3) {
            this.s = sc6.M0(2131745256, null);
        } else if (b == 2) {
            this.s = sc6.M0(2131745245, null);
        } else if (wo5Var != null && wo5Var.c == 2) {
            this.s = sc6.M0(2131744053, null);
        } else {
            this.s = sc6.M0(2131745243, null);
        }
        this.s = new SpannableStringBuilder(this.s);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.s);
        spannableStringBuilder.append((CharSequence) " l");
        spannableStringBuilder.setSpan(new fn2(2131232250, 0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        this.w = spannableStringBuilder;
        this.x = false;
        this.y.i(this.s, false, true);
        this.y.setOnClickListener(new k1(this, (byte) 14));
        this.E = new FrameLayout(context);
        eb0Var.addView(this.y, que.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f));
        eb0Var.addView(this.E, que.d(-1, 80.0f, 80, 8.0f, 16.0f, 8.0f, 64.0f));
        eb0Var.addView(this.actionBar);
        eb0Var.addView(this.I);
        eb0Var.addView(this.e, que.c(-1.0f, -1));
        bb1 bb1Var = new bb1(eb0Var);
        this.L = bb1Var;
        bb1Var.h = new ya0(this, (byte) 0);
        this.fragmentView = eb0Var;
        return eb0Var;
    }

    public final void f0() {
        ValueAnimator valueAnimator = this.H;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.H.cancel();
            this.H = null;
        }
    }

    public final void g0() {
        if (getParentActivity() == null) {
            return;
        }
        if (this.n) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = sc6.M0(2131746997, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.U = M0;
            hdVar.S = sc6.M0(2131751362, null);
            alertDialog$Builder.j(sc6.M0(2131747299, null), new za0(this, (byte) 1));
            alertDialog$Builder.g(sc6.M0(2131752562, null), null);
            showDialog(hdVar);
            hdVar.h();
            return;
        }
        finishFragment();
    }

    public final boolean h0() {
        if (pdc.h(this.currentAccount).p()) {
            return false;
        }
        fb0 fb0Var = this.a;
        jb0 jb0Var = fb0Var.h;
        if ((jb0Var == null || !jb0Var.b) && !fb0Var.n) {
            return false;
        }
        return true;
    }

    public final void i0() {
        int i;
        File file;
        rp6 rp6Var;
        if (this.a.getImageReceiver() != null && this.a.getImageReceiver().C()) {
            if (h0()) {
                new e31(this.E, this.resourceProvider).Q(2131624213, 36, gl.O2(sc6.M0(2131746786, null), -1, 2, new ya0(this, (byte) 1), null)).j();
                return;
            }
            i01 i01Var = this.J;
            if (i01Var != null) {
                fb0 fb0Var = this.a;
                jb0 jb0Var = fb0Var.h;
                long j = fb0Var.a;
                TLRPC.Document document = fb0Var.b;
                ob0 ob0Var = (ob0) i01Var.c;
                boolean z = ChatAttachAlertPhotoLayout.t1;
                s12 s12Var = ((ChatAttachAlertPhotoLayout) i01Var.b).b;
                HashMap hashMap = ChatAttachAlertPhotoLayout.v1;
                hashMap.clear();
                Bitmap createBitmap = Bitmap.createBitmap(800, 800, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                l25 l25Var = new l25();
                if (jb0Var != null) {
                    i = 0;
                    l25Var.d(jb0Var.c, jb0Var.d, jb0Var.e, jb0Var.f);
                } else {
                    i = 0;
                    int[] iArr = d0[0];
                    l25Var.d(iArr[0], iArr[1], iArr[2], iArr[3]);
                }
                l25Var.b(0.0f, 0.0f, 800.0f, 800.0f);
                canvas.drawRect(0.0f, 0.0f, 800.0f, 800.0f, l25Var.c);
                File A = tc4.A(4);
                StringBuilder sb = new StringBuilder();
                byte b = 4;
                sb.append(kha.p());
                sb.append("avatar_background.png");
                File file2 = new File(A, sb.toString());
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
                ImageReceiver imageReceiver = fb0Var.getImageReceiver();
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
                File file3 = new File(tc4.A(4), kha.p() + "avatar_background.png");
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
                if (fb0Var.getImageReceiver().m() == null && fb0Var.getImageReceiver().y() == null) {
                    rp6Var = new rp6(0, file3.getPath(), 0, false, 0, 0);
                } else {
                    rp6Var = new rp6(0, file.getPath(), 0, false, 0, 0);
                    rp6Var.c = file3.getPath();
                    if (fb0Var.a != 0) {
                        TLRPC.TL_videoSizeEmojiMarkup tL_videoSizeEmojiMarkup = new TLRPC.TL_videoSizeEmojiMarkup();
                        tL_videoSizeEmojiMarkup.emoji_id = fb0Var.a;
                        tL_videoSizeEmojiMarkup.background_colors.add(Integer.valueOf(fb0Var.h.c));
                        int i2 = fb0Var.h.d;
                        if (i2 != 0) {
                            tL_videoSizeEmojiMarkup.background_colors.add(Integer.valueOf(i2));
                        }
                        int i3 = fb0Var.h.e;
                        if (i3 != 0) {
                            tL_videoSizeEmojiMarkup.background_colors.add(Integer.valueOf(i3));
                        }
                        int i4 = fb0Var.h.f;
                        if (i4 != 0) {
                            tL_videoSizeEmojiMarkup.background_colors.add(Integer.valueOf(i4));
                        }
                        rp6Var.S = tL_videoSizeEmojiMarkup;
                    } else if (fb0Var.b != null) {
                        TLRPC.TL_videoSizeStickerMarkup tL_videoSizeStickerMarkup = new TLRPC.TL_videoSizeStickerMarkup();
                        TLRPC.Document document2 = fb0Var.b;
                        tL_videoSizeStickerMarkup.sticker_id = document2.id;
                        tL_videoSizeStickerMarkup.stickerset = y57.i1(document2);
                        tL_videoSizeStickerMarkup.background_colors.add(Integer.valueOf(fb0Var.h.c));
                        int i5 = fb0Var.h.d;
                        if (i5 != 0) {
                            tL_videoSizeStickerMarkup.background_colors.add(Integer.valueOf(i5));
                        }
                        int i6 = fb0Var.h.e;
                        if (i6 != 0) {
                            tL_videoSizeStickerMarkup.background_colors.add(Integer.valueOf(i6));
                        }
                        int i7 = fb0Var.h.f;
                        if (i7 != 0) {
                            tL_videoSizeStickerMarkup.background_colors.add(Integer.valueOf(i7));
                        }
                        rp6Var.S = tL_videoSizeStickerMarkup;
                    }
                    fhc fhcVar = new fhc();
                    rp6Var.s = fhcVar;
                    fhcVar.o = file.getPath();
                    fhc fhcVar2 = rp6Var.s;
                    fhcVar2.k = 800;
                    fhcVar2.l = 800;
                    fhcVar2.h = 800;
                    fhcVar2.i = 800;
                    fhcVar2.I = true;
                    fhcVar2.m = -1;
                    fhcVar2.t = true;
                    fhcVar2.a = 0L;
                    fhcVar2.d = 0.0f;
                    fhcVar2.b = fb0Var.getDuration();
                    fhc fhcVar3 = rp6Var.s;
                    fhcVar3.n = 30;
                    fhcVar3.c = 0L;
                    long j2 = fhcVar3.b;
                    fhcVar3.q = (int) ((((float) j2) / 1000.0f) * 115200.0f);
                    fhcVar3.r = j2;
                    dhc dhcVar = new dhc();
                    dhcVar.a = (byte) 0;
                    if (document == null) {
                        document = vl.e(pdc.t0, j);
                    }
                    if (document != null) {
                        dhcVar.q = 560;
                        dhcVar.r = 560;
                        dhcVar.f = 0.7f;
                        dhcVar.g = 0.7f;
                        dhcVar.c = 0.15f;
                        dhcVar.d = 0.15f;
                        dhcVar.B = document;
                        dhcVar.C = null;
                        tc4.H(pdc.t0);
                        dhcVar.j = tc4.K(document, null, true, true).getAbsolutePath();
                        dhcVar.s = 0.13f;
                        if (y57.K2(document, true) || y57.N4(document)) {
                            boolean K2 = y57.K2(document, true);
                            byte b2 = dhcVar.b;
                            if (K2) {
                                b = 1;
                            }
                            dhcVar.b = (byte) (b2 | b);
                        }
                        if (y57.B4(document)) {
                            dhcVar.l = -1;
                            dhcVar.b = (byte) (dhcVar.b | 8);
                        }
                        rp6Var.s.G = new ArrayList();
                        rp6Var.s.G.add(dhcVar);
                    }
                }
                hashMap.put(-1, rp6Var);
                ChatAttachAlertPhotoLayout.w1.add(-1);
                s12Var.W3.z0(7, true, false, 0, 0, 0L, s12Var.b1(), false, 0L);
                if (!ob0Var.R) {
                    e eVar = s12Var.Z1;
                    if (eVar != null) {
                        eVar.removeSelfFromStack();
                    }
                    ob0Var.finishFragment();
                }
            }
            if (this.R) {
                finishFragment();
            }
        }
    }

    @Override
    public final boolean isLightStatusBar() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ob0.isLightStatusBar():boolean");
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return false;
    }

    public final void j0(boolean z, boolean z2, boolean z3) {
        float f;
        if (this.V) {
            return;
        }
        f0();
        float f2 = this.F;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.H = ValueAnimator.ofFloat(f2, f);
        if (z2) {
            this.a.x = this.F;
            ep7.e().k(ep7.u4, new Object[0]);
        }
        this.H.addUpdateListener(new d20((byte) 1, this, z2));
        this.H.addListener(new y5(this, z, z2, (byte) 2));
        ValueAnimator valueAnimator = this.H;
        if (z3) {
            valueAnimator.setInterpolator(t43.h);
            this.H.setDuration(350L);
            this.H.setStartDelay(150L);
        } else {
            valueAnimator.setInterpolator(t43.f);
            this.H.setDuration(250L);
        }
        this.H.start();
    }

    public final void k0(boolean z, long j, TLRPC.Document document) {
        fb0 fb0Var = this.a;
        fb0Var.a = j;
        fb0Var.b = document;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        mb0 mb0Var = fb0Var.c;
        if (i == 0) {
            mb0Var.setAnimatedEmojiDrawable(null);
            this.a.c.getImageReceiver().Z(io5.b(document), "100_100", null, null, vp3.f(document, pqb.m6, 0.2f, null), 0L, "tgs", document, 0);
        } else {
            mb0Var.setAnimatedEmojiDrawable(new vl(14, this.currentAccount, j));
            this.a.c.getImageReceiver().f();
        }
        if (this.a.getImageReceiver() != null && this.a.getImageReceiver().m() != null) {
            this.a.getImageReceiver().m().y(0L, true, false);
        }
        if (this.a.getImageReceiver() != null && this.a.getImageReceiver().y() != null) {
            this.a.getImageReceiver().y().I(0, false, true);
        }
        this.n = true;
        q0();
    }

    public final void l0(boolean z, float f) {
        boolean z2;
        this.F = f;
        float f2 = ((this.d - this.c) - gl.m) * f;
        if (this.O == 0.0f) {
            this.r.setTranslationY(f2);
            this.y.setTranslationY(f2);
        }
        this.a.setTranslationY(((-(this.d - this.c)) / 2.0f) * f);
        this.fragmentView.invalidate();
        if (z) {
            fb0 fb0Var = this.a;
            if (f > 0.5f) {
                z2 = true;
            } else {
                z2 = false;
            }
            fb0Var.setExpanded(z2);
        }
    }

    public final void m0(float f) {
        if (this.b0 != f) {
            this.b0 = f;
            int f2 = en2.f(f, -16777216, -1);
            int o = en2.o(f2, 60);
            this.I.H(f2, false);
            this.S.setBackground(pqb.f0(o, 3, -1));
        }
    }

    public final void n0(long j) {
        fb0 fb0Var = this.a;
        if (fb0Var == 0) {
            return;
        }
        ?? obj = new Object();
        int[] iArr = d0[0];
        obj.c = iArr[0];
        obj.d = iArr[1];
        obj.e = iArr[2];
        obj.f = iArr[3];
        fb0Var.b(obj, false);
        q0();
        fb0 fb0Var2 = this.a;
        fb0Var2.a = j;
        fb0Var2.c.setAnimatedEmojiDrawable(new vl(14, this.currentAccount, j));
        this.K.C1(obj);
        this.b.setForUser(false);
    }

    public final void o0(qb0 qb0Var) {
        jb0 backgroundGradient = qb0Var.getBackgroundGradient();
        fb0 fb0Var = this.a;
        if (fb0Var == null) {
            return;
        }
        fb0Var.b(backgroundGradient, false);
        q0();
        if (qb0Var.getAnimatedEmoji() != null) {
            long h = qb0Var.getAnimatedEmoji().h();
            fb0 fb0Var2 = this.a;
            fb0Var2.a = h;
            fb0Var2.c.setAnimatedEmojiDrawable(new vl(14, this.currentAccount, h));
        }
        this.K.C1(backgroundGradient);
        this.b.setForUser(false);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (this.n) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = sc6.M0(2131746997, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.U = M0;
                hdVar.S = sc6.M0(2131751362, null);
                alertDialog$Builder.j(sc6.M0(2131747299, null), new za0(this, (byte) 0));
                alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                showDialog(hdVar);
                hdVar.h();
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final void onResume() {
        super.onResume();
        gl.W2(getParentActivity(), getClassGuid());
    }

    public final void p0(TLRPC.VideoSize videoSize) {
        int i;
        int i2;
        int i3;
        ?? obj = new Object();
        obj.c = en2.o(videoSize.background_colors.get(0).intValue(), 255);
        if (videoSize.background_colors.size() > 1) {
            i = en2.o(videoSize.background_colors.get(1).intValue(), 255);
        } else {
            i = 0;
        }
        obj.d = i;
        if (videoSize.background_colors.size() > 2) {
            i2 = en2.o(videoSize.background_colors.get(2).intValue(), 255);
        } else {
            i2 = 0;
        }
        obj.e = i2;
        if (videoSize.background_colors.size() > 3) {
            i3 = en2.o(videoSize.background_colors.get(3).intValue(), 255);
        } else {
            i3 = 0;
        }
        obj.f = i3;
        this.a.b(obj, false);
        q0();
        TLRPC.Document document = null;
        if (videoSize instanceof TLRPC.TL_videoSizeEmojiMarkup) {
            k0(false, ((TLRPC.TL_videoSizeEmojiMarkup) videoSize).emoji_id, null);
        } else {
            TLRPC.TL_videoSizeStickerMarkup tL_videoSizeStickerMarkup = new TLRPC.TL_videoSizeStickerMarkup();
            TLRPC.TL_messages_stickerSet n0 = ot6.d0(this.currentAccount).n0(tL_videoSizeStickerMarkup.stickerset, false);
            if (n0 != null) {
                for (int i4 = 0; i4 < n0.documents.size(); i4++) {
                    if (n0.documents.get(i4).id == tL_videoSizeStickerMarkup.sticker_id) {
                        document = n0.documents.get(i4);
                    }
                }
            }
            k0(false, 0L, document);
        }
        this.K.C1(obj);
        this.b.setForUser(true);
    }

    public final void q0() {
        CharSequence charSequence;
        boolean h0 = h0();
        if (this.x != h0) {
            d51 d51Var = this.y;
            this.x = h0;
            if (h0) {
                charSequence = this.w;
            } else {
                charSequence = this.s;
            }
            d51Var.i(charSequence, true, true);
        }
    }
}
