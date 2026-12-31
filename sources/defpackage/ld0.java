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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class ld0 extends e {
    public static final int[][] i0 = {new int[]{-11302949, -11562789, -10430789, -11480359}, new int[]{-11229725, -12014137, -10234219, -10819908}, new int[]{-12927610, -11158198, -3355566, -5191850}, new int[]{-8164117, -5281560, -2200166, -2525971}, new int[]{-1287263, -1350281, -1337532, -885148}, new int[]{-1419145, -1936819, -742839, -1014448}, new int[]{-1017772, -1212871, -998847, -1003446}};
    public static final int[][] j0 = {new int[]{-7035984, -9667705}, new int[]{-1334949, -6199504}, new int[]{-1525432, -4686800}, new int[]{-11117215, -12893369}, new int[]{-15000805, -16777216}, new int[]{-10588271, -12496267}, new int[]{-5344541, -7842635}, new int[]{-5278276, -7777898}, new int[]{-4036162, -7650428}, new int[]{-2459992, -5351279}, new int[]{-1678221, -5814951}, new int[]{-9659148, -10720532}, new int[]{-12149549, -13731672}, new int[]{-12350279, -13802877}, new int[]{-10046854, -13404051}, new int[]{-8276302, -11822442}, new int[]{-10760507, -13200754}, new int[]{-10496401, -13525130}, new int[]{-1668548, -2862189}, new int[]{-9706766, -10062345}, new int[]{-3838476, -10456076}, new int[]{-1324753, -11225016}, new int[]{-10046854, -13404051}, new int[]{-3492512, -7569348}, new int[]{-5394320, -9732780}, new int[]{-7039865, -9408414}, new int[]{-5202023, -7373198}, new int[]{-3701922, -6397115}, new int[]{-4427695, -6859449}, new int[]{-7379371, -9944001}};
    public FrameLayout H;
    public float I;
    public boolean J;
    public ValueAnimator K;
    public o11 L;
    public hd0 M;
    public bc1 N;
    public boolean O;
    public ValueAnimator P;
    public float Q;
    public final Paint R;
    public int S;
    public boolean T;
    public yc0 U;
    public final fr5 V;
    public boolean W;
    public TextView X;
    public TextView Y;
    public final hr5 Z;
    public cd0 a;
    public int a0;
    public ed0 b;
    public final Paint b0;
    public int c;
    public rx8 c0;
    public int d;
    public soa d0;
    public View e;
    public hn0 e0;
    public boolean f;
    public float f0;
    public final tm6 g0;
    public boolean h;
    public gd0 h0;
    public boolean n;
    public nve r;
    public CharSequence s;
    public SpannableStringBuilder w;
    public boolean x;
    public k61 y;

    public ld0(hr5 hr5Var, fr5 fr5Var) {
        super(null);
        this.R = new Paint();
        this.T = true;
        this.b0 = new Paint();
        this.f0 = -1.0f;
        this.g0 = new tm6(this, (byte) 7);
        this.Z = hr5Var;
        this.V = fr5Var;
    }

    public final void A0() {
        CharSequence charSequence;
        boolean s0 = s0();
        if (this.x != s0) {
            k61 k61Var = this.y;
            this.x = s0;
            if (s0) {
                charSequence = this.w;
            } else {
                charSequence = this.s;
            }
            k61Var.i(charSequence, true, true);
        }
    }

    public final void B0() {
        cd0 cd0Var;
        float f;
        rx8 rx8Var = this.c0;
        if (rx8Var != null && (cd0Var = this.a) != null) {
            if (this.W) {
                f = 0.0f;
            } else {
                f = cd0Var.s.c * (1.0f - this.Q);
            }
            float f2 = 1.0f - f;
            boolean z = false;
            if (this.f0 != f2) {
                this.f0 = f2;
                if (rx8Var.m != f2) {
                    rx8Var.m = f2;
                    rx8Var.b();
                }
                this.simpleActionBar.d0(en2.f(f, getThemedColor(ave.A6), -1), false);
                this.simpleActionBar.h0();
            }
            soa soaVar = this.d0;
            if (f > 0.5f) {
                z = true;
            }
            soaVar.c(z, true);
        }
    }

    @Override
    public final View createView(Context context) {
        String M0;
        this.hasOwnBackground = true;
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(rf6.M0(2131746812, null));
        this.simpleActionBar.setTitlesAlpha(0.0f);
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 6));
        poa poaVar = this.simpleActionBar;
        fr5 fr5Var = this.V;
        if (fr5Var != null && fr5Var.c == 2) {
            M0 = rf6.M0(2131743821, null);
        } else {
            M0 = rf6.M0(2131745042, null);
        }
        soa D = poaVar.D(1, M0, null, null);
        this.d0 = D;
        D.a(true, false);
        this.d0.c(false, false);
        this.r = new nve((byte) 2, getParentActivity(), this);
        bd0 bd0Var = new bd0(this, context);
        bwe.h(ave.U6, null, bd0Var);
        this.r.setClipChildren(false);
        this.r.setClipToPadding(false);
        this.r.setPadding(0, pm.m, 0, 0);
        this.r.setOrientation(1);
        nve nveVar = this.r;
        cd0 cd0Var = new cd0(this, getParentActivity(), bd0Var);
        this.a = cd0Var;
        nveVar.addView(cd0Var);
        TextView textView = new TextView(getParentActivity());
        this.Y = textView;
        textView.setText(rf6.M0(2131752062, null));
        TextView textView2 = this.Y;
        int i = ave.s6;
        bwe.X(textView2, i, null);
        this.Y.setTextSize(1, 14.0f);
        this.Y.setGravity(17);
        this.r.addView(this.Y, g2i.t(-1, -2, 0, 21, 10, 21, 10));
        dd0 dd0Var = new dd0(this, getParentActivity());
        hd0 hd0Var = new hd0(this, getParentActivity());
        this.M = hd0Var;
        dd0Var.addView(hd0Var);
        this.r.addView(dd0Var, g2i.t(-1, 48, 0, 12, 0, 12, 0));
        TextView textView3 = new TextView(getParentActivity());
        this.X = textView3;
        textView3.setText(rf6.M0(2131752054, null));
        bwe.X(this.X, i, null);
        this.X.setTextSize(1, 14.0f);
        this.X.setGravity(17);
        this.r.addView(this.X, g2i.t(-1, -2, 0, 21, 18, 21, 10));
        ed0 ed0Var = new ed0(this, this, getParentActivity(), getThemedColor(ave.A6));
        this.b = ed0Var;
        ed0Var.V = true;
        ed0Var.setAnimationsEnabled(this.fragmentBeginToShow);
        this.b.setClipChildren(false);
        this.r.addView(this.b, g2i.t(-1, -1, 0, 12, 0, 12, 12));
        this.r.setClipChildren(false);
        bd0Var.addView(this.r, g2i.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 64.0f));
        View view = new View(getParentActivity());
        this.e = view;
        view.setVisibility(8);
        k61 k61Var = new k61(this.resourceProvider, context, true);
        this.y = k61Var;
        k61Var.f();
        this.y.d.r(false, false);
        byte b = this.Z.Z;
        if (b == 1) {
            this.s = rf6.M0(2131745062, null);
        } else if (b == 3) {
            this.s = rf6.M0(2131745059, null);
        } else if (b == 2) {
            this.s = rf6.M0(2131745048, null);
        } else if (fr5Var != null && fr5Var.c == 2) {
            this.s = rf6.M0(2131743821, null);
        } else {
            this.s = rf6.M0(2131745046, null);
        }
        this.s = new SpannableStringBuilder(this.s);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.s);
        spannableStringBuilder.append((CharSequence) " l");
        spannableStringBuilder.setSpan(new fn2(2131232257, 0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        this.w = spannableStringBuilder;
        this.x = false;
        this.y.i(this.s, false, true);
        this.y.setOnClickListener(new j1(this, (byte) 16));
        this.H = new FrameLayout(context);
        bd0Var.addView(this.y, g2i.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f));
        bd0Var.addView(this.H, g2i.d(-1, 80.0f, 80, 8.0f, 16.0f, 8.0f, 64.0f));
        xh0 baseSimpleGlass = getBaseSimpleGlass();
        rx8 rx8Var = new rx8(this.glassEngine, baseSimpleGlass);
        this.c0 = rx8Var;
        rx8Var.c(1.0f);
        this.simpleActionBar.setButtonsGlass(this.c0.d);
        this.simpleActionBar.setMenuGlassStroke(false);
        baseSimpleGlass.k(bd0Var, this.simpleActionBar, this.resourceProvider);
        poa poaVar2 = this.simpleActionBar;
        rx8 rx8Var2 = this.c0;
        en0 en0Var = rx8Var2.e;
        h45 h45Var = rx8Var2.f;
        poaVar2.E0 = en0Var;
        poaVar2.F0 = h45Var;
        poaVar2.setBackground(null);
        this.e0 = u3h.m(this.resourceProvider);
        this.simpleActionBar.setButtonsGlassColorProvider(this.g0);
        baseSimpleGlass.p = new xc0(this, (byte) 0);
        B0();
        bd0Var.addView(this.e, g2i.c(-1.0f, -1));
        bc1 bc1Var = new bc1(bd0Var);
        this.N = bc1Var;
        bc1Var.h = new vc0(this, (byte) 0);
        bd0Var.setClipToPadding(false);
        this.fragmentView = bd0Var;
        return bd0Var;
    }

    @Override
    public final boolean isLightStatusBar() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ld0.isLightStatusBar():boolean");
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (this.n) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = rf6.M0(2131746810, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.X = M0;
                bfVar.V = rf6.M0(2131751328, null);
                alertDialog$Builder.j(rf6.M0(2131747112, null), new wc0(this, (byte) 0));
                alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                showDialog(bfVar);
                bfVar.i();
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        View view = this.fragmentView;
        if (view != null) {
            view.setPadding(0, 0, 0, Math.max(i4, this.a0));
        }
    }

    @Override
    public final qbg onInsetsInternal(View view, qbg qbgVar) {
        this.a0 = qbgVar.a.f(8).d;
        return super.onInsetsInternal(view, qbgVar);
    }

    @Override
    public final void onResume() {
        super.onResume();
        pm.a3(getParentActivity(), getClassGuid());
    }

    public final void r0() {
        ValueAnimator valueAnimator = this.K;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.K.cancel();
            this.K = null;
        }
    }

    public final boolean s0() {
        if (zhf.h(this.currentAccount).p()) {
            return false;
        }
        cd0 cd0Var = this.a;
        gd0 gd0Var = cd0Var.h;
        if ((gd0Var == null || !gd0Var.b) && !cd0Var.n) {
            return false;
        }
        return true;
    }

    public final void t0() {
        int i;
        File file;
        ds6 ds6Var;
        if (this.a.getImageReceiver() != null && this.a.getImageReceiver().B()) {
            if (s0()) {
                new j41(this.H, this.resourceProvider).Q(2131624228, 36, pm.S2(rf6.M0(2131746598, null), -1, 2, new vc0(this, (byte) 1), null)).j();
                return;
            }
            o11 o11Var = this.L;
            if (o11Var != null) {
                cd0 cd0Var = this.a;
                gd0 gd0Var = cd0Var.h;
                long j = cd0Var.a;
                TLRPC.Document document = cd0Var.b;
                ld0 ld0Var = (ld0) o11Var.c;
                boolean z = ChatAttachAlertPhotoLayout.T1;
                s12 s12Var = ((ChatAttachAlertPhotoLayout) o11Var.b).d;
                HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
                hashMap.clear();
                Bitmap createBitmap = Bitmap.createBitmap(800, 800, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                g65 g65Var = new g65();
                if (gd0Var != null) {
                    i = 0;
                    g65Var.d(gd0Var.c, gd0Var.d, gd0Var.e, gd0Var.f);
                } else {
                    i = 0;
                    int[] iArr = i0[0];
                    g65Var.d(iArr[0], iArr[1], iArr[2], iArr[3]);
                }
                g65Var.b(0.0f, 0.0f, 800.0f, 800.0f);
                canvas.drawRect(0.0f, 0.0f, 800.0f, 800.0f, g65Var.c);
                File B = le4.B(4);
                StringBuilder sb = new StringBuilder();
                byte b = 4;
                sb.append(oia.p());
                sb.append("avatar_background.png");
                File file2 = new File(B, sb.toString());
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
                ImageReceiver imageReceiver = cd0Var.getImageReceiver();
                if (imageReceiver.l() != null) {
                    Bitmap p = imageReceiver.l().p();
                    ImageReceiver imageReceiver2 = new ImageReceiver(null);
                    imageReceiver2.d0(p);
                    imageReceiver2.g0(120.0f, 120.0f, 560.0f, 560.0f);
                    imageReceiver2.o0(72);
                    imageReceiver2.g(canvas);
                    imageReceiver2.f();
                    p.recycle();
                    file = file2;
                } else {
                    if (imageReceiver.x() != null) {
                        file = file2;
                        imageReceiver.x().J(0, false, true);
                    } else {
                        file = file2;
                    }
                    imageReceiver.g0(120.0f, 120.0f, 560.0f, 560.0f);
                    imageReceiver.o0(72);
                    imageReceiver.g(canvas);
                }
                File file3 = new File(le4.B(4), oia.p() + "avatar_background.png");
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
                if (cd0Var.getImageReceiver().l() == null && cd0Var.getImageReceiver().x() == null) {
                    ds6Var = new ds6(0, file3.getPath(), 0, false, 0, 0);
                } else {
                    ds6Var = new ds6(0, file.getPath(), 0, false, 0, 0);
                    ds6Var.c = file3.getPath();
                    if (cd0Var.a != 0) {
                        ?? dbdVar = new dbd();
                        dbdVar.emoji_id = cd0Var.a;
                        dbdVar.background_colors.add(Integer.valueOf(cd0Var.h.c));
                        int i2 = cd0Var.h.d;
                        if (i2 != 0) {
                            dbdVar.background_colors.add(Integer.valueOf(i2));
                        }
                        int i3 = cd0Var.h.e;
                        if (i3 != 0) {
                            dbdVar.background_colors.add(Integer.valueOf(i3));
                        }
                        int i4 = cd0Var.h.f;
                        if (i4 != 0) {
                            dbdVar.background_colors.add(Integer.valueOf(i4));
                        }
                        ds6Var.S = dbdVar;
                    } else if (cd0Var.b != null) {
                        ?? dbdVar2 = new dbd();
                        TLRPC.Document document2 = cd0Var.b;
                        dbdVar2.sticker_id = document2.id;
                        dbdVar2.stickerset = z77.o1(document2);
                        dbdVar2.background_colors.add(Integer.valueOf(cd0Var.h.c));
                        int i5 = cd0Var.h.d;
                        if (i5 != 0) {
                            dbdVar2.background_colors.add(Integer.valueOf(i5));
                        }
                        int i6 = cd0Var.h.e;
                        if (i6 != 0) {
                            dbdVar2.background_colors.add(Integer.valueOf(i6));
                        }
                        int i7 = cd0Var.h.f;
                        if (i7 != 0) {
                            dbdVar2.background_colors.add(Integer.valueOf(i7));
                        }
                        ds6Var.S = dbdVar2;
                    }
                    bmf bmfVar = new bmf();
                    ds6Var.s = bmfVar;
                    bmfVar.o = file.getPath();
                    bmf bmfVar2 = ds6Var.s;
                    bmfVar2.k = 800;
                    bmfVar2.l = 800;
                    bmfVar2.h = 800;
                    bmfVar2.i = 800;
                    bmfVar2.J = true;
                    bmfVar2.m = -1;
                    bmfVar2.u = true;
                    bmfVar2.a = 0L;
                    bmfVar2.d = 0.0f;
                    bmfVar2.b = cd0Var.getDuration();
                    bmf bmfVar3 = ds6Var.s;
                    bmfVar3.n = 30;
                    bmfVar3.c = 0L;
                    long j2 = bmfVar3.b;
                    bmfVar3.q = (int) ((((float) j2) / 1000.0f) * 115200.0f);
                    bmfVar3.r = j2;
                    zlf zlfVar = new zlf();
                    zlfVar.a = (byte) 0;
                    if (document == null) {
                        document = en.e(zhf.w0, j);
                    }
                    if (document != null) {
                        zlfVar.q = 560;
                        zlfVar.r = 560;
                        zlfVar.f = 0.7f;
                        zlfVar.g = 0.7f;
                        zlfVar.c = 0.15f;
                        zlfVar.d = 0.15f;
                        zlfVar.B = document;
                        zlfVar.C = null;
                        le4.I(zhf.w0);
                        zlfVar.j = le4.M(document, null, true, true).getAbsolutePath();
                        zlfVar.s = 0.13f;
                        if (z77.W2(document, true) || z77.c5(document)) {
                            boolean W2 = z77.W2(document, true);
                            byte b2 = zlfVar.b;
                            if (W2) {
                                b = 1;
                            }
                            zlfVar.b = (byte) (b2 | b);
                        }
                        if (z77.P4(document)) {
                            zlfVar.l = -1;
                            zlfVar.b = (byte) (zlfVar.b | 8);
                        }
                        ds6Var.s.H = new ArrayList();
                        ds6Var.s.H.add(zlfVar);
                    }
                }
                hashMap.put(-1, ds6Var);
                ChatAttachAlertPhotoLayout.W1.add(-1);
                s12Var.g3.l1(7, true, false, 0, 0, 0L, s12Var.v0(), false, 0L);
                if (!ld0Var.T) {
                    e eVar = s12Var.n1;
                    if (eVar != null) {
                        eVar.removeSelfFromStack();
                    }
                    ld0Var.finishFragment();
                }
            }
            if (this.T) {
                finishFragment();
            }
        }
    }

    public final void u0(boolean z, boolean z2, boolean z3) {
        float f;
        if (this.W) {
            return;
        }
        r0();
        float f2 = this.I;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.K = ValueAnimator.ofFloat(f2, f);
        if (z2) {
            this.a.x = this.I;
            ws7.e().k(ws7.A4, new Object[0]);
        }
        this.K.addUpdateListener(new z30(this, z2, (byte) 1));
        this.K.addListener(new z5(this, z, z2, (byte) 2));
        ValueAnimator valueAnimator = this.K;
        if (z3) {
            valueAnimator.setInterpolator(t43.h);
            this.K.setDuration(350L);
            this.K.setStartDelay(150L);
        } else {
            valueAnimator.setInterpolator(t43.f);
            this.K.setDuration(250L);
        }
        this.K.start();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(boolean z, long j, TLRPC.Document document) {
        cd0 cd0Var = this.a;
        cd0Var.a = j;
        cd0Var.b = document;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        jd0 jd0Var = cd0Var.c;
        if (i == 0) {
            jd0Var.setAnimatedEmojiDrawable(null);
            this.a.c.getImageReceiver().X(tq5.c(document), "100_100", null, null, lr3.f(document, ave.g6, 0.2f, null), 0L, "tgs", document, 0);
        } else {
            jd0Var.setAnimatedEmojiDrawable(new en(14, this.currentAccount, j));
            this.a.c.getImageReceiver().f();
        }
        if (this.a.getImageReceiver() != null && this.a.getImageReceiver().l() != null) {
            this.a.getImageReceiver().l().y(0L, true, false);
        }
        if (this.a.getImageReceiver() != null && this.a.getImageReceiver().x() != null) {
            this.a.getImageReceiver().x().J(0, false, true);
        }
        this.n = true;
        A0();
    }

    public final void w0(boolean z, float f) {
        boolean z2;
        this.I = f;
        float f2 = ((this.d - this.c) - pm.m) * f;
        if (this.Q == 0.0f) {
            this.r.setTranslationY(f2);
            this.y.setTranslationY(f2);
        }
        this.a.setTranslationY(((-(this.d - this.c)) / 2.0f) * f);
        this.fragmentView.invalidate();
        if (z) {
            cd0 cd0Var = this.a;
            if (f > 0.5f) {
                z2 = true;
            } else {
                z2 = false;
            }
            cd0Var.setExpanded(z2);
        }
    }

    public final void x0(long j) {
        cd0 cd0Var = this.a;
        if (cd0Var == 0) {
            return;
        }
        ?? obj = new Object();
        int[] iArr = i0[0];
        obj.c = iArr[0];
        obj.d = iArr[1];
        obj.e = iArr[2];
        obj.f = iArr[3];
        cd0Var.b(obj, false);
        A0();
        cd0 cd0Var2 = this.a;
        cd0Var2.a = j;
        cd0Var2.c.setAnimatedEmojiDrawable(new en(14, this.currentAccount, j));
        this.M.I1(obj);
        this.b.setForUser(false);
    }

    public final void y0(md0 md0Var) {
        gd0 backgroundGradient = md0Var.getBackgroundGradient();
        cd0 cd0Var = this.a;
        if (cd0Var == null) {
            return;
        }
        cd0Var.b(backgroundGradient, false);
        A0();
        if (md0Var.getAnimatedEmoji() != null) {
            long h = md0Var.getAnimatedEmoji().h();
            cd0 cd0Var2 = this.a;
            cd0Var2.a = h;
            cd0Var2.c.setAnimatedEmojiDrawable(new en(14, this.currentAccount, h));
        }
        this.M.I1(backgroundGradient);
        this.b.setForUser(false);
    }

    public final void z0(dbd dbdVar) {
        int i;
        int i2;
        int i3;
        ?? obj = new Object();
        obj.c = en2.p(dbdVar.background_colors.get(0).intValue(), 255);
        if (dbdVar.background_colors.size() > 1) {
            i = en2.p(dbdVar.background_colors.get(1).intValue(), 255);
        } else {
            i = 0;
        }
        obj.d = i;
        if (dbdVar.background_colors.size() > 2) {
            i2 = en2.p(dbdVar.background_colors.get(2).intValue(), 255);
        } else {
            i2 = 0;
        }
        obj.e = i2;
        if (dbdVar.background_colors.size() > 3) {
            i3 = en2.p(dbdVar.background_colors.get(3).intValue(), 255);
        } else {
            i3 = 0;
        }
        obj.f = i3;
        this.a.b(obj, false);
        A0();
        TLRPC.Document document = null;
        if (dbdVar instanceof fbd) {
            v0(false, ((fbd) dbdVar).emoji_id, null);
        } else {
            ?? dbdVar2 = new dbd();
            dpd o0 = cw6.e0(this.currentAccount).o0(dbdVar2.stickerset, false);
            if (o0 != null) {
                for (int i4 = 0; i4 < o0.documents.size(); i4++) {
                    if (o0.documents.get(i4).id == dbdVar2.sticker_id) {
                        document = o0.documents.get(i4);
                    }
                }
            }
            v0(false, 0L, document);
        }
        this.M.I1(obj);
        this.b.setForUser(true);
    }
}
