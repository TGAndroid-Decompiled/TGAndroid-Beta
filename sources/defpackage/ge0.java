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
public final class ge0 extends e {
    public static final int[][] i0 = {new int[]{-11302949, -11562789, -10430789, -11480359}, new int[]{-11229725, -12014137, -10234219, -10819908}, new int[]{-12927610, -11158198, -3355566, -5191850}, new int[]{-8164117, -5281560, -2200166, -2525971}, new int[]{-1287263, -1350281, -1337532, -885148}, new int[]{-1419145, -1936819, -742839, -1014448}, new int[]{-1017772, -1212871, -998847, -1003446}};
    public static final int[][] j0 = {new int[]{-7035984, -9667705}, new int[]{-1334949, -6199504}, new int[]{-1525432, -4686800}, new int[]{-11117215, -12893369}, new int[]{-15000805, -16777216}, new int[]{-10588271, -12496267}, new int[]{-5344541, -7842635}, new int[]{-5278276, -7777898}, new int[]{-4036162, -7650428}, new int[]{-2459992, -5351279}, new int[]{-1678221, -5814951}, new int[]{-9659148, -10720532}, new int[]{-12149549, -13731672}, new int[]{-12350279, -13802877}, new int[]{-10046854, -13404051}, new int[]{-8276302, -11822442}, new int[]{-10760507, -13200754}, new int[]{-10496401, -13525130}, new int[]{-1668548, -2862189}, new int[]{-9706766, -10062345}, new int[]{-3838476, -10456076}, new int[]{-1324753, -11225016}, new int[]{-10046854, -13404051}, new int[]{-3492512, -7569348}, new int[]{-5394320, -9732780}, new int[]{-7039865, -9408414}, new int[]{-5202023, -7373198}, new int[]{-3701922, -6397115}, new int[]{-4427695, -6859449}, new int[]{-7379371, -9944001}};
    public FrameLayout H;
    public float I;
    public boolean J;
    public ValueAnimator K;
    public a31 L;
    public ce0 M;
    public xd1 N;
    public boolean O;
    public ValueAnimator P;
    public float Q;
    public final Paint R;
    public int S;
    public boolean T;
    public td0 U;
    public final c06 V;
    public boolean W;
    public TextView X;
    public TextView Y;
    public final e06 Z;
    public xd0 a;
    public int a0;
    public zd0 b;
    public final Paint b0;
    public int c;
    public x99 c0;
    public int d;
    public q4b d0;
    public View e;
    public jo0 e0;
    public boolean f;
    public float f0;
    public final kb5 g0;
    public boolean h;
    public be0 h0;
    public boolean n;
    public csd r;
    public CharSequence s;
    public SpannableStringBuilder w;
    public boolean x;
    public z71 y;

    public ge0(e06 e06Var, c06 c06Var) {
        super(null);
        this.R = new Paint();
        this.T = true;
        this.b0 = new Paint();
        this.f0 = -1.0f;
        this.g0 = new kb5(this);
        this.Z = e06Var;
        this.V = c06Var;
    }

    public final void A0(TLRPC.VideoSize videoSize) {
        int i;
        int i2;
        int i3;
        ?? obj = new Object();
        obj.c = gr2.p(videoSize.background_colors.get(0).intValue(), 255);
        if (videoSize.background_colors.size() > 1) {
            i = gr2.p(videoSize.background_colors.get(1).intValue(), 255);
        } else {
            i = 0;
        }
        obj.d = i;
        if (videoSize.background_colors.size() > 2) {
            i2 = gr2.p(videoSize.background_colors.get(2).intValue(), 255);
        } else {
            i2 = 0;
        }
        obj.e = i2;
        if (videoSize.background_colors.size() > 3) {
            i3 = gr2.p(videoSize.background_colors.get(3).intValue(), 255);
        } else {
            i3 = 0;
        }
        obj.f = i3;
        this.a.b(obj, false);
        B0();
        TLRPC.Document document = null;
        if (videoSize instanceof TLRPC.TL_videoSizeEmojiMarkup) {
            w0(false, ((TLRPC.TL_videoSizeEmojiMarkup) videoSize).emoji_id, null);
        } else {
            TLRPC.TL_videoSizeStickerMarkup tL_videoSizeStickerMarkup = new TLRPC.TL_videoSizeStickerMarkup();
            TLRPC.TL_messages_stickerSet o0 = q57.e0(this.currentAccount).o0(tL_videoSizeStickerMarkup.stickerset, false);
            if (o0 != null) {
                for (int i4 = 0; i4 < o0.documents.size(); i4++) {
                    if (o0.documents.get(i4).id == tL_videoSizeStickerMarkup.sticker_id) {
                        document = o0.documents.get(i4);
                    }
                }
            }
            w0(false, 0L, document);
        }
        this.M.I1(obj);
        this.b.setForUser(true);
    }

    public final void B0() {
        CharSequence charSequence;
        boolean t0 = t0();
        if (this.x != t0) {
            z71 z71Var = this.y;
            this.x = t0;
            if (t0) {
                charSequence = this.w;
            } else {
                charSequence = this.s;
            }
            z71Var.i(charSequence, true, true);
        }
    }

    public final void C0() {
        xd0 xd0Var;
        float f;
        x99 x99Var = this.c0;
        if (x99Var != null && (xd0Var = this.a) != null) {
            if (this.W) {
                f = 0.0f;
            } else {
                f = xd0Var.s.c * (1.0f - this.Q);
            }
            float f2 = 1.0f - f;
            boolean z = false;
            if (this.f0 != f2) {
                this.f0 = f2;
                if (x99Var.m != f2) {
                    x99Var.m = f2;
                    x99Var.b();
                }
                this.simpleActionBar.d0(gr2.f(f, getThemedColor(ord.A6), -1), false);
                this.simpleActionBar.i0();
            }
            q4b q4bVar = this.d0;
            if (f > 0.5f) {
                z = true;
            }
            q4bVar.c(z, true);
        }
    }

    @Override
    public final View createView(Context context) {
        String M0;
        this.hasOwnBackground = true;
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(qo6.M0(2131746845, null));
        this.simpleActionBar.setTitlesAlpha(0.0f);
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 6));
        n4b n4bVar = this.simpleActionBar;
        c06 c06Var = this.V;
        if (c06Var != null && c06Var.c == 2) {
            M0 = qo6.M0(2131743857, null);
        } else {
            M0 = qo6.M0(2131745075, null);
        }
        q4b D = n4bVar.D(1, M0, null, null);
        this.d0 = D;
        D.a(true, false);
        this.d0.c(false, false);
        this.r = new csd((byte) 2, getParentActivity(), this);
        wd0 wd0Var = new wd0(this, context);
        qsd.h(ord.U6, null, wd0Var);
        this.r.setClipChildren(false);
        this.r.setClipToPadding(false);
        this.r.setPadding(0, an.m, 0, 0);
        this.r.setOrientation(1);
        csd csdVar = this.r;
        xd0 xd0Var = new xd0(this, getParentActivity(), wd0Var);
        this.a = xd0Var;
        csdVar.addView(xd0Var);
        TextView textView = new TextView(getParentActivity());
        this.Y = textView;
        textView.setText(qo6.M0(2131752062, null));
        TextView textView2 = this.Y;
        int i = ord.s6;
        qsd.X(textView2, i, null);
        this.Y.setTextSize(1, 14.0f);
        this.Y.setGravity(17);
        this.r.addView(this.Y, tzg.t(-1, -2, 0, 21, 10, 21, 10));
        yd0 yd0Var = new yd0(this, getParentActivity());
        ce0 ce0Var = new ce0(this, getParentActivity());
        this.M = ce0Var;
        yd0Var.addView(ce0Var);
        this.r.addView(yd0Var, tzg.t(-1, 48, 0, 12, 0, 12, 0));
        TextView textView3 = new TextView(getParentActivity());
        this.X = textView3;
        textView3.setText(qo6.M0(2131752054, null));
        qsd.X(this.X, i, null);
        this.X.setTextSize(1, 14.0f);
        this.X.setGravity(17);
        this.r.addView(this.X, tzg.t(-1, -2, 0, 21, 18, 21, 10));
        zd0 zd0Var = new zd0(this, this, getParentActivity(), getThemedColor(ord.A6));
        this.b = zd0Var;
        zd0Var.V = true;
        zd0Var.setAnimationsEnabled(this.fragmentBeginToShow);
        this.b.setClipChildren(false);
        this.r.addView(this.b, tzg.t(-1, -1, 0, 12, 0, 12, 12));
        this.r.setClipChildren(false);
        wd0Var.addView(this.r, tzg.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 64.0f));
        View view = new View(getParentActivity());
        this.e = view;
        view.setVisibility(8);
        z71 z71Var = new z71(this.resourceProvider, context, true);
        this.y = z71Var;
        z71Var.f();
        this.y.d.r(false, false);
        byte b = this.Z.Z;
        if (b == 1) {
            this.s = qo6.M0(2131745095, null);
        } else if (b == 3) {
            this.s = qo6.M0(2131745092, null);
        } else if (b == 2) {
            this.s = qo6.M0(2131745081, null);
        } else if (c06Var != null && c06Var.c == 2) {
            this.s = qo6.M0(2131743857, null);
        } else {
            this.s = qo6.M0(2131745079, null);
        }
        this.s = new SpannableStringBuilder(this.s);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.s);
        spannableStringBuilder.append((CharSequence) " l");
        spannableStringBuilder.setSpan(new hr2(2131232257, 0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        this.w = spannableStringBuilder;
        this.x = false;
        this.y.i(this.s, false, true);
        this.y.setOnClickListener(new j1(this, (byte) 16));
        this.H = new FrameLayout(context);
        wd0Var.addView(this.y, tzg.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f));
        wd0Var.addView(this.H, tzg.d(-1, 80.0f, 80, 8.0f, 16.0f, 8.0f, 64.0f));
        wi0 baseSimpleGlass = getBaseSimpleGlass();
        x99 x99Var = new x99(this.glassEngine, baseSimpleGlass);
        this.c0 = x99Var;
        x99Var.c(1.0f);
        this.simpleActionBar.setButtonsGlass(this.c0.d);
        this.simpleActionBar.setMenuGlassStroke(false);
        baseSimpleGlass.k(wd0Var, this.simpleActionBar, this.resourceProvider);
        n4b n4bVar2 = this.simpleActionBar;
        x99 x99Var2 = this.c0;
        go0 go0Var = x99Var2.e;
        cb5 cb5Var = x99Var2.f;
        n4bVar2.E0 = go0Var;
        n4bVar2.F0 = cb5Var;
        n4bVar2.setBackground(null);
        this.e0 = r1g.m(this.resourceProvider);
        this.simpleActionBar.setButtonsGlassColorProvider(this.g0);
        baseSimpleGlass.p = new sd0(this, (byte) 0);
        C0();
        wd0Var.addView(this.e, tzg.c(-1.0f, -1));
        xd1 xd1Var = new xd1(wd0Var);
        this.N = xd1Var;
        xd1Var.h = new qd0(this, (byte) 0);
        wd0Var.setClipToPadding(false);
        this.fragmentView = wd0Var;
        return wd0Var;
    }

    @Override
    public final boolean isLightStatusBar() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ge0.isLightStatusBar():boolean");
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
                String M0 = qo6.M0(2131746843, null);
                df dfVar = alertDialog$Builder.a;
                dfVar.X = M0;
                dfVar.V = qo6.M0(2131751328, null);
                alertDialog$Builder.j(qo6.M0(2131747145, null), new rd0(this, (byte) 0));
                alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                showDialog(dfVar);
                dfVar.i();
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
    public final w9f onInsetsInternal(View view, w9f w9fVar) {
        this.a0 = w9fVar.a.f(8).d;
        return super.onInsetsInternal(view, w9fVar);
    }

    @Override
    public final void onResume() {
        super.onResume();
        an.a3(getParentActivity(), getClassGuid());
    }

    public final void s0() {
        ValueAnimator valueAnimator = this.K;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.K.cancel();
            this.K = null;
        }
    }

    public final boolean t0() {
        if (mfe.h(this.currentAccount).p()) {
            return false;
        }
        xd0 xd0Var = this.a;
        be0 be0Var = xd0Var.h;
        if ((be0Var == null || !be0Var.b) && !xd0Var.n) {
            return false;
        }
        return true;
    }

    public final void u0() {
        int i;
        File file;
        t17 t17Var;
        if (this.a.getImageReceiver() != null && this.a.getImageReceiver().B()) {
            if (t0()) {
                new x51(this.H, this.resourceProvider).Q(2131624228, 36, an.S2(qo6.M0(2131746631, null), -1, 2, new qd0(this, (byte) 1), null)).j();
                return;
            }
            a31 a31Var = this.L;
            if (a31Var != null) {
                xd0 xd0Var = this.a;
                be0 be0Var = xd0Var.h;
                long j = xd0Var.a;
                TLRPC.Document document = xd0Var.b;
                ge0 ge0Var = (ge0) a31Var.c;
                boolean z = ChatAttachAlertPhotoLayout.T1;
                t42 t42Var = ((ChatAttachAlertPhotoLayout) a31Var.b).d;
                HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
                hashMap.clear();
                Bitmap createBitmap = Bitmap.createBitmap(800, 800, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                dd5 dd5Var = new dd5();
                if (be0Var != null) {
                    i = 0;
                    dd5Var.d(be0Var.c, be0Var.d, be0Var.e, be0Var.f);
                } else {
                    i = 0;
                    int[] iArr = i0[0];
                    dd5Var.d(iArr[0], iArr[1], iArr[2], iArr[3]);
                }
                dd5Var.b(0.0f, 0.0f, 800.0f, 800.0f);
                canvas.drawRect(0.0f, 0.0f, 800.0f, 800.0f, dd5Var.c);
                File B = hk4.B(4);
                StringBuilder sb = new StringBuilder();
                byte b = 4;
                sb.append(pxa.p());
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
                ImageReceiver imageReceiver = xd0Var.getImageReceiver();
                if (imageReceiver.l() != null) {
                    Bitmap p = imageReceiver.l().p();
                    ImageReceiver imageReceiver2 = new ImageReceiver(null);
                    imageReceiver2.e0(p);
                    imageReceiver2.h0(120.0f, 120.0f, 560.0f, 560.0f);
                    imageReceiver2.p0(72);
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
                    imageReceiver.h0(120.0f, 120.0f, 560.0f, 560.0f);
                    imageReceiver.p0(72);
                    imageReceiver.g(canvas);
                }
                File file3 = new File(hk4.B(4), pxa.p() + "avatar_background.png");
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
                if (xd0Var.getImageReceiver().l() == null && xd0Var.getImageReceiver().x() == null) {
                    t17Var = new t17(0, file3.getPath(), 0, false, 0, 0);
                } else {
                    t17Var = new t17(0, file.getPath(), 0, false, 0, 0);
                    t17Var.c = file3.getPath();
                    if (xd0Var.a != 0) {
                        TLRPC.TL_videoSizeEmojiMarkup tL_videoSizeEmojiMarkup = new TLRPC.TL_videoSizeEmojiMarkup();
                        tL_videoSizeEmojiMarkup.emoji_id = xd0Var.a;
                        tL_videoSizeEmojiMarkup.background_colors.add(Integer.valueOf(xd0Var.h.c));
                        int i2 = xd0Var.h.d;
                        if (i2 != 0) {
                            tL_videoSizeEmojiMarkup.background_colors.add(Integer.valueOf(i2));
                        }
                        int i3 = xd0Var.h.e;
                        if (i3 != 0) {
                            tL_videoSizeEmojiMarkup.background_colors.add(Integer.valueOf(i3));
                        }
                        int i4 = xd0Var.h.f;
                        if (i4 != 0) {
                            tL_videoSizeEmojiMarkup.background_colors.add(Integer.valueOf(i4));
                        }
                        t17Var.S = tL_videoSizeEmojiMarkup;
                    } else if (xd0Var.b != null) {
                        TLRPC.TL_videoSizeStickerMarkup tL_videoSizeStickerMarkup = new TLRPC.TL_videoSizeStickerMarkup();
                        TLRPC.Document document2 = xd0Var.b;
                        tL_videoSizeStickerMarkup.sticker_id = document2.id;
                        tL_videoSizeStickerMarkup.stickerset = vh7.m1(document2);
                        tL_videoSizeStickerMarkup.background_colors.add(Integer.valueOf(xd0Var.h.c));
                        int i5 = xd0Var.h.d;
                        if (i5 != 0) {
                            tL_videoSizeStickerMarkup.background_colors.add(Integer.valueOf(i5));
                        }
                        int i6 = xd0Var.h.e;
                        if (i6 != 0) {
                            tL_videoSizeStickerMarkup.background_colors.add(Integer.valueOf(i6));
                        }
                        int i7 = xd0Var.h.f;
                        if (i7 != 0) {
                            tL_videoSizeStickerMarkup.background_colors.add(Integer.valueOf(i7));
                        }
                        t17Var.S = tL_videoSizeStickerMarkup;
                    }
                    sje sjeVar = new sje();
                    t17Var.s = sjeVar;
                    sjeVar.o = file.getPath();
                    sje sjeVar2 = t17Var.s;
                    sjeVar2.k = 800;
                    sjeVar2.l = 800;
                    sjeVar2.h = 800;
                    sjeVar2.i = 800;
                    sjeVar2.J = true;
                    sjeVar2.m = -1;
                    sjeVar2.u = true;
                    sjeVar2.a = 0L;
                    sjeVar2.d = 0.0f;
                    sjeVar2.b = xd0Var.getDuration();
                    sje sjeVar3 = t17Var.s;
                    sjeVar3.n = 30;
                    sjeVar3.c = 0L;
                    long j2 = sjeVar3.b;
                    sjeVar3.q = (int) ((((float) j2) / 1000.0f) * 115200.0f);
                    sjeVar3.r = j2;
                    qje qjeVar = new qje();
                    qjeVar.a = (byte) 0;
                    if (document == null) {
                        document = pn.e(mfe.w0, j);
                    }
                    if (document != null) {
                        qjeVar.q = 560;
                        qjeVar.r = 560;
                        qjeVar.f = 0.7f;
                        qjeVar.g = 0.7f;
                        qjeVar.c = 0.15f;
                        qjeVar.d = 0.15f;
                        qjeVar.B = document;
                        qjeVar.C = null;
                        hk4.I(mfe.w0);
                        qjeVar.j = hk4.M(document, null, true, true).getAbsolutePath();
                        qjeVar.s = 0.13f;
                        if (vh7.U2(document, true) || vh7.a5(document)) {
                            boolean U2 = vh7.U2(document, true);
                            byte b2 = qjeVar.b;
                            if (U2) {
                                b = 1;
                            }
                            qjeVar.b = (byte) (b2 | b);
                        }
                        if (vh7.N4(document)) {
                            qjeVar.l = -1;
                            qjeVar.b = (byte) (qjeVar.b | 8);
                        }
                        t17Var.s.H = new ArrayList();
                        t17Var.s.H.add(qjeVar);
                    }
                }
                hashMap.put(-1, t17Var);
                ChatAttachAlertPhotoLayout.W1.add(-1);
                t42Var.g3.J0(7, true, false, 0, 0, 0L, t42Var.w0(), false, 0L);
                if (!ge0Var.T) {
                    e eVar = t42Var.n1;
                    if (eVar != null) {
                        eVar.removeSelfFromStack();
                    }
                    ge0Var.finishFragment();
                }
            }
            if (this.T) {
                finishFragment();
            }
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(boolean z, boolean z2, boolean z3) {
        float f;
        if (this.W) {
            return;
        }
        s0();
        float f2 = this.I;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.K = ValueAnimator.ofFloat(f2, f);
        if (z2) {
            this.a.x = this.I;
            e38.e().k(e38.A4, new Object[0]);
        }
        this.K.addUpdateListener(new t40((byte) 1, this, z2));
        this.K.addListener(new y5(this, z, z2, (byte) 2));
        ValueAnimator valueAnimator = this.K;
        if (z3) {
            valueAnimator.setInterpolator(d93.h);
            this.K.setDuration(350L);
            this.K.setStartDelay(150L);
        } else {
            valueAnimator.setInterpolator(d93.f);
            this.K.setDuration(250L);
        }
        this.K.start();
    }

    public final void w0(boolean z, long j, TLRPC.Document document) {
        xd0 xd0Var = this.a;
        xd0Var.a = j;
        xd0Var.b = document;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        ee0 ee0Var = xd0Var.c;
        if (i == 0) {
            ee0Var.setAnimatedEmojiDrawable(null);
            this.a.c.getImageReceiver().Y(oz5.b(document), "100_100", null, null, bw3.f(document, ord.g6, 0.2f, null), 0L, "tgs", document, 0);
        } else {
            ee0Var.setAnimatedEmojiDrawable(new pn(14, this.currentAccount, j));
            this.a.c.getImageReceiver().f();
        }
        if (this.a.getImageReceiver() != null && this.a.getImageReceiver().l() != null) {
            this.a.getImageReceiver().l().y(0L, true, false);
        }
        if (this.a.getImageReceiver() != null && this.a.getImageReceiver().x() != null) {
            this.a.getImageReceiver().x().J(0, false, true);
        }
        this.n = true;
        B0();
    }

    public final void x0(boolean z, float f) {
        boolean z2;
        this.I = f;
        float f2 = ((this.d - this.c) - an.m) * f;
        if (this.Q == 0.0f) {
            this.r.setTranslationY(f2);
            this.y.setTranslationY(f2);
        }
        this.a.setTranslationY(((-(this.d - this.c)) / 2.0f) * f);
        this.fragmentView.invalidate();
        if (z) {
            xd0 xd0Var = this.a;
            if (f > 0.5f) {
                z2 = true;
            } else {
                z2 = false;
            }
            xd0Var.setExpanded(z2);
        }
    }

    public final void y0(long j) {
        xd0 xd0Var = this.a;
        if (xd0Var == 0) {
            return;
        }
        ?? obj = new Object();
        int[] iArr = i0[0];
        obj.c = iArr[0];
        obj.d = iArr[1];
        obj.e = iArr[2];
        obj.f = iArr[3];
        xd0Var.b(obj, false);
        B0();
        xd0 xd0Var2 = this.a;
        xd0Var2.a = j;
        xd0Var2.c.setAnimatedEmojiDrawable(new pn(14, this.currentAccount, j));
        this.M.I1(obj);
        this.b.setForUser(false);
    }

    public final void z0(ie0 ie0Var) {
        be0 backgroundGradient = ie0Var.getBackgroundGradient();
        xd0 xd0Var = this.a;
        if (xd0Var == null) {
            return;
        }
        xd0Var.b(backgroundGradient, false);
        B0();
        if (ie0Var.getAnimatedEmoji() != null) {
            long h = ie0Var.getAnimatedEmoji().h();
            xd0 xd0Var2 = this.a;
            xd0Var2.a = h;
            xd0Var2.c.setAnimatedEmojiDrawable(new pn(14, this.currentAccount, h));
        }
        this.M.I1(backgroundGradient);
        this.b.setForUser(false);
    }
}
