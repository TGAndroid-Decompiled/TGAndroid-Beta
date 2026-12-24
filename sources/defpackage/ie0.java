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
public final class ie0 extends e {
    public static final int[][] i0 = {new int[]{-11302949, -11562789, -10430789, -11480359}, new int[]{-11229725, -12014137, -10234219, -10819908}, new int[]{-12927610, -11158198, -3355566, -5191850}, new int[]{-8164117, -5281560, -2200166, -2525971}, new int[]{-1287263, -1350281, -1337532, -885148}, new int[]{-1419145, -1936819, -742839, -1014448}, new int[]{-1017772, -1212871, -998847, -1003446}};
    public static final int[][] j0 = {new int[]{-7035984, -9667705}, new int[]{-1334949, -6199504}, new int[]{-1525432, -4686800}, new int[]{-11117215, -12893369}, new int[]{-15000805, -16777216}, new int[]{-10588271, -12496267}, new int[]{-5344541, -7842635}, new int[]{-5278276, -7777898}, new int[]{-4036162, -7650428}, new int[]{-2459992, -5351279}, new int[]{-1678221, -5814951}, new int[]{-9659148, -10720532}, new int[]{-12149549, -13731672}, new int[]{-12350279, -13802877}, new int[]{-10046854, -13404051}, new int[]{-8276302, -11822442}, new int[]{-10760507, -13200754}, new int[]{-10496401, -13525130}, new int[]{-1668548, -2862189}, new int[]{-9706766, -10062345}, new int[]{-3838476, -10456076}, new int[]{-1324753, -11225016}, new int[]{-10046854, -13404051}, new int[]{-3492512, -7569348}, new int[]{-5394320, -9732780}, new int[]{-7039865, -9408414}, new int[]{-5202023, -7373198}, new int[]{-3701922, -6397115}, new int[]{-4427695, -6859449}, new int[]{-7379371, -9944001}};
    public FrameLayout H;
    public float I;
    public boolean J;
    public ValueAnimator K;
    public g31 L;
    public ee0 M;
    public de1 N;
    public boolean O;
    public ValueAnimator P;
    public float Q;
    public final Paint R;
    public int S;
    public boolean T;
    public vd0 U;
    public final k06 V;
    public boolean W;
    public TextView X;
    public TextView Y;
    public final m06 Z;
    public zd0 a;
    public int a0;
    public be0 b;
    public final Paint b0;
    public int c;
    public ba9 c0;
    public int d;
    public y4b d0;
    public View e;
    public no0 e0;
    public boolean f;
    public float f0;
    public final qb5 g0;
    public boolean h;
    public de0 h0;
    public boolean n;
    public z8c r;
    public CharSequence s;
    public SpannableStringBuilder w;
    public boolean x;
    public f81 y;

    public ie0(m06 m06Var, k06 k06Var) {
        super(null);
        this.R = new Paint();
        this.T = true;
        this.b0 = new Paint();
        this.f0 = -1.0f;
        this.g0 = new qb5(this);
        this.Z = m06Var;
        this.V = k06Var;
    }

    public final void A0(TLRPC.VideoSize videoSize) {
        int i;
        int i2;
        int i3;
        ?? obj = new Object();
        obj.c = or2.p(videoSize.background_colors.get(0).intValue(), 255);
        if (videoSize.background_colors.size() > 1) {
            i = or2.p(videoSize.background_colors.get(1).intValue(), 255);
        } else {
            i = 0;
        }
        obj.d = i;
        if (videoSize.background_colors.size() > 2) {
            i2 = or2.p(videoSize.background_colors.get(2).intValue(), 255);
        } else {
            i2 = 0;
        }
        obj.e = i2;
        if (videoSize.background_colors.size() > 3) {
            i3 = or2.p(videoSize.background_colors.get(3).intValue(), 255);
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
            TLRPC.TL_messages_stickerSet o0 = x57.e0(this.currentAccount).o0(tL_videoSizeStickerMarkup.stickerset, false);
            if (o0 != null) {
                for (int i4 = 0; i4 < o0.documents.size(); i4++) {
                    if (o0.documents.get(i4).id == tL_videoSizeStickerMarkup.sticker_id) {
                        document = o0.documents.get(i4);
                    }
                }
            }
            w0(false, 0L, document);
        }
        this.M.H1(obj);
        this.b.setForUser(true);
    }

    public final void B0() {
        CharSequence charSequence;
        boolean s0 = s0();
        if (this.x != s0) {
            f81 f81Var = this.y;
            this.x = s0;
            if (s0) {
                charSequence = this.w;
            } else {
                charSequence = this.s;
            }
            f81Var.i(charSequence, true, true);
        }
    }

    public final void C0() {
        zd0 zd0Var;
        float f;
        ba9 ba9Var = this.c0;
        if (ba9Var != null && (zd0Var = this.a) != null) {
            if (this.W) {
                f = 0.0f;
            } else {
                f = zd0Var.s.c * (1.0f - this.Q);
            }
            float f2 = 1.0f - f;
            boolean z = false;
            if (this.f0 != f2) {
                this.f0 = f2;
                if (ba9Var.m != f2) {
                    ba9Var.m = f2;
                    ba9Var.b();
                }
                this.simpleActionBar.c0(or2.f(f, getThemedColor(l8c.A6), -1), false);
                this.simpleActionBar.g0();
            }
            y4b y4bVar = this.d0;
            if (f > 0.5f) {
                z = true;
            }
            y4bVar.c(z, true);
        }
    }

    @Override
    public final View createView(Context context) {
        String M0;
        this.hasOwnBackground = true;
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(xo6.M0(2131746842, null));
        this.simpleActionBar.setTitlesAlpha(0.0f);
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 6));
        v4b v4bVar = this.simpleActionBar;
        k06 k06Var = this.V;
        if (k06Var != null && k06Var.c == 2) {
            M0 = xo6.M0(2131743854, null);
        } else {
            M0 = xo6.M0(2131745072, null);
        }
        y4b D = v4bVar.D(1, M0, null, null);
        this.d0 = D;
        D.a(true, false);
        this.d0.c(false, false);
        this.r = new z8c((byte) 2, getParentActivity(), this);
        yd0 yd0Var = new yd0(this, context);
        n9c.h(l8c.U6, null, yd0Var);
        this.r.setClipChildren(false);
        this.r.setClipToPadding(false);
        this.r.setPadding(0, cn.m, 0, 0);
        this.r.setOrientation(1);
        z8c z8cVar = this.r;
        zd0 zd0Var = new zd0(this, getParentActivity(), yd0Var);
        this.a = zd0Var;
        z8cVar.addView(zd0Var);
        TextView textView = new TextView(getParentActivity());
        this.Y = textView;
        textView.setText(xo6.M0(2131752062, null));
        TextView textView2 = this.Y;
        int i = l8c.s6;
        n9c.X(textView2, i, null);
        this.Y.setTextSize(1, 14.0f);
        this.Y.setGravity(17);
        this.r.addView(this.Y, mgf.t(-1, -2, 0, 21, 10, 21, 10));
        ae0 ae0Var = new ae0(this, getParentActivity());
        ee0 ee0Var = new ee0(this, getParentActivity());
        this.M = ee0Var;
        ae0Var.addView(ee0Var);
        this.r.addView(ae0Var, mgf.t(-1, 48, 0, 12, 0, 12, 0));
        TextView textView3 = new TextView(getParentActivity());
        this.X = textView3;
        textView3.setText(xo6.M0(2131752054, null));
        n9c.X(this.X, i, null);
        this.X.setTextSize(1, 14.0f);
        this.X.setGravity(17);
        this.r.addView(this.X, mgf.t(-1, -2, 0, 21, 18, 21, 10));
        be0 be0Var = new be0(this, this, getParentActivity(), getThemedColor(l8c.A6));
        this.b = be0Var;
        be0Var.V = true;
        be0Var.setAnimationsEnabled(this.fragmentBeginToShow);
        this.b.setClipChildren(false);
        this.r.addView(this.b, mgf.t(-1, -1, 0, 12, 0, 12, 12));
        this.r.setClipChildren(false);
        yd0Var.addView(this.r, mgf.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 64.0f));
        View view = new View(getParentActivity());
        this.e = view;
        view.setVisibility(8);
        f81 f81Var = new f81(this.resourceProvider, context, true);
        this.y = f81Var;
        f81Var.f();
        this.y.d.r(false, false);
        byte b = this.Z.Z;
        if (b == 1) {
            this.s = xo6.M0(2131745092, null);
        } else if (b == 3) {
            this.s = xo6.M0(2131745089, null);
        } else if (b == 2) {
            this.s = xo6.M0(2131745078, null);
        } else if (k06Var != null && k06Var.c == 2) {
            this.s = xo6.M0(2131743854, null);
        } else {
            this.s = xo6.M0(2131745076, null);
        }
        this.s = new SpannableStringBuilder(this.s);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.s);
        spannableStringBuilder.append((CharSequence) " l");
        spannableStringBuilder.setSpan(new pr2(2131232257, 0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        this.w = spannableStringBuilder;
        this.x = false;
        this.y.i(this.s, false, true);
        this.y.setOnClickListener(new j1(this, (byte) 16));
        this.H = new FrameLayout(context);
        yd0Var.addView(this.y, mgf.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f));
        yd0Var.addView(this.H, mgf.d(-1, 80.0f, 80, 8.0f, 16.0f, 8.0f, 64.0f));
        zi0 baseSimpleGlass = getBaseSimpleGlass();
        ba9 ba9Var = new ba9(this.glassEngine, baseSimpleGlass);
        this.c0 = ba9Var;
        ba9Var.c(1.0f);
        this.simpleActionBar.setButtonsGlass(this.c0.d);
        this.simpleActionBar.setMenuGlassStroke(false);
        baseSimpleGlass.k(yd0Var, this.simpleActionBar, this.resourceProvider);
        v4b v4bVar2 = this.simpleActionBar;
        ba9 ba9Var2 = this.c0;
        ko0 ko0Var = ba9Var2.e;
        ib5 ib5Var = ba9Var2.f;
        v4bVar2.E0 = ko0Var;
        v4bVar2.F0 = ib5Var;
        v4bVar2.setBackground(null);
        this.e0 = fie.m(this.resourceProvider);
        this.simpleActionBar.setButtonsGlassColorProvider(this.g0);
        baseSimpleGlass.p = new ud0(this, (byte) 0);
        C0();
        yd0Var.addView(this.e, mgf.c(-1.0f, -1));
        de1 de1Var = new de1(yd0Var);
        this.N = de1Var;
        de1Var.h = new sd0(this, (byte) 0);
        yd0Var.setClipToPadding(false);
        this.fragmentView = yd0Var;
        return yd0Var;
    }

    @Override
    public final boolean isLightStatusBar() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ie0.isLightStatusBar():boolean");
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
                String M0 = xo6.M0(2131746840, null);
                ef efVar = alertDialog$Builder.a;
                efVar.X = M0;
                efVar.V = xo6.M0(2131751328, null);
                alertDialog$Builder.j(xo6.M0(2131747142, null), new td0(this, (byte) 0));
                alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                showDialog(efVar);
                efVar.i();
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
    public final rqd onInsetsInternal(View view, rqd rqdVar) {
        this.a0 = rqdVar.a.f(8).d;
        return super.onInsetsInternal(view, rqdVar);
    }

    @Override
    public final void onResume() {
        super.onResume();
        cn.Z2(getParentActivity(), getClassGuid());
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
        if (hwc.h(this.currentAccount).p()) {
            return false;
        }
        zd0 zd0Var = this.a;
        de0 de0Var = zd0Var.h;
        if ((de0Var == null || !de0Var.b) && !zd0Var.n) {
            return false;
        }
        return true;
    }

    public final void t0() {
        int i;
        File file;
        a27 a27Var;
        if (this.a.getImageReceiver() != null && this.a.getImageReceiver().B()) {
            if (s0()) {
                new d61(this.H, this.resourceProvider).Q(2131624228, 36, cn.R2(xo6.M0(2131746628, null), -1, 2, new sd0(this, (byte) 1), null)).j();
                return;
            }
            g31 g31Var = this.L;
            if (g31Var != null) {
                zd0 zd0Var = this.a;
                de0 de0Var = zd0Var.h;
                long j = zd0Var.a;
                TLRPC.Document document = zd0Var.b;
                ie0 ie0Var = (ie0) g31Var.c;
                boolean z = ChatAttachAlertPhotoLayout.T1;
                a52 a52Var = ((ChatAttachAlertPhotoLayout) g31Var.b).d;
                HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
                hashMap.clear();
                Bitmap createBitmap = Bitmap.createBitmap(800, 800, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                jd5 jd5Var = new jd5();
                if (de0Var != null) {
                    i = 0;
                    jd5Var.d(de0Var.c, de0Var.d, de0Var.e, de0Var.f);
                } else {
                    i = 0;
                    int[] iArr = i0[0];
                    jd5Var.d(iArr[0], iArr[1], iArr[2], iArr[3]);
                }
                jd5Var.b(0.0f, 0.0f, 800.0f, 800.0f);
                canvas.drawRect(0.0f, 0.0f, 800.0f, 800.0f, jd5Var.c);
                File B = ok4.B(4);
                StringBuilder sb = new StringBuilder();
                byte b = 4;
                sb.append(yxa.p());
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
                ImageReceiver imageReceiver = zd0Var.getImageReceiver();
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
                File file3 = new File(ok4.B(4), yxa.p() + "avatar_background.png");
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
                if (zd0Var.getImageReceiver().l() == null && zd0Var.getImageReceiver().x() == null) {
                    a27Var = new a27(0, file3.getPath(), 0, false, 0, 0);
                } else {
                    a27Var = new a27(0, file.getPath(), 0, false, 0, 0);
                    a27Var.c = file3.getPath();
                    if (zd0Var.a != 0) {
                        TLRPC.TL_videoSizeEmojiMarkup tL_videoSizeEmojiMarkup = new TLRPC.TL_videoSizeEmojiMarkup();
                        tL_videoSizeEmojiMarkup.emoji_id = zd0Var.a;
                        tL_videoSizeEmojiMarkup.background_colors.add(Integer.valueOf(zd0Var.h.c));
                        int i2 = zd0Var.h.d;
                        if (i2 != 0) {
                            tL_videoSizeEmojiMarkup.background_colors.add(Integer.valueOf(i2));
                        }
                        int i3 = zd0Var.h.e;
                        if (i3 != 0) {
                            tL_videoSizeEmojiMarkup.background_colors.add(Integer.valueOf(i3));
                        }
                        int i4 = zd0Var.h.f;
                        if (i4 != 0) {
                            tL_videoSizeEmojiMarkup.background_colors.add(Integer.valueOf(i4));
                        }
                        a27Var.S = tL_videoSizeEmojiMarkup;
                    } else if (zd0Var.b != null) {
                        TLRPC.TL_videoSizeStickerMarkup tL_videoSizeStickerMarkup = new TLRPC.TL_videoSizeStickerMarkup();
                        TLRPC.Document document2 = zd0Var.b;
                        tL_videoSizeStickerMarkup.sticker_id = document2.id;
                        tL_videoSizeStickerMarkup.stickerset = fi7.m1(document2);
                        tL_videoSizeStickerMarkup.background_colors.add(Integer.valueOf(zd0Var.h.c));
                        int i5 = zd0Var.h.d;
                        if (i5 != 0) {
                            tL_videoSizeStickerMarkup.background_colors.add(Integer.valueOf(i5));
                        }
                        int i6 = zd0Var.h.e;
                        if (i6 != 0) {
                            tL_videoSizeStickerMarkup.background_colors.add(Integer.valueOf(i6));
                        }
                        int i7 = zd0Var.h.f;
                        if (i7 != 0) {
                            tL_videoSizeStickerMarkup.background_colors.add(Integer.valueOf(i7));
                        }
                        a27Var.S = tL_videoSizeStickerMarkup;
                    }
                    n0d n0dVar = new n0d();
                    a27Var.s = n0dVar;
                    n0dVar.o = file.getPath();
                    n0d n0dVar2 = a27Var.s;
                    n0dVar2.k = 800;
                    n0dVar2.l = 800;
                    n0dVar2.h = 800;
                    n0dVar2.i = 800;
                    n0dVar2.J = true;
                    n0dVar2.m = -1;
                    n0dVar2.u = true;
                    n0dVar2.a = 0L;
                    n0dVar2.d = 0.0f;
                    n0dVar2.b = zd0Var.getDuration();
                    n0d n0dVar3 = a27Var.s;
                    n0dVar3.n = 30;
                    n0dVar3.c = 0L;
                    long j2 = n0dVar3.b;
                    n0dVar3.q = (int) ((((float) j2) / 1000.0f) * 115200.0f);
                    n0dVar3.r = j2;
                    l0d l0dVar = new l0d();
                    l0dVar.a = (byte) 0;
                    if (document == null) {
                        document = rn.e(hwc.w0, j);
                    }
                    if (document != null) {
                        l0dVar.q = 560;
                        l0dVar.r = 560;
                        l0dVar.f = 0.7f;
                        l0dVar.g = 0.7f;
                        l0dVar.c = 0.15f;
                        l0dVar.d = 0.15f;
                        l0dVar.B = document;
                        l0dVar.C = null;
                        ok4.I(hwc.w0);
                        l0dVar.j = ok4.M(document, null, true, true).getAbsolutePath();
                        l0dVar.s = 0.13f;
                        if (fi7.U2(document, true) || fi7.a5(document)) {
                            boolean U2 = fi7.U2(document, true);
                            byte b2 = l0dVar.b;
                            if (U2) {
                                b = 1;
                            }
                            l0dVar.b = (byte) (b2 | b);
                        }
                        if (fi7.N4(document)) {
                            l0dVar.l = -1;
                            l0dVar.b = (byte) (l0dVar.b | 8);
                        }
                        a27Var.s.H = new ArrayList();
                        a27Var.s.H.add(l0dVar);
                    }
                }
                hashMap.put(-1, a27Var);
                ChatAttachAlertPhotoLayout.W1.add(-1);
                a52Var.g3.J0(7, true, false, 0, 0, 0L, a52Var.w0(), false, 0L);
                if (!ie0Var.T) {
                    e eVar = a52Var.n1;
                    if (eVar != null) {
                        eVar.removeSelfFromStack();
                    }
                    ie0Var.finishFragment();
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
            j38.e().k(j38.A4, new Object[0]);
        }
        this.K.addUpdateListener(new v40((byte) 1, this, z2));
        this.K.addListener(new y5(this, z, z2, (byte) 2));
        ValueAnimator valueAnimator = this.K;
        if (z3) {
            valueAnimator.setInterpolator(m93.h);
            this.K.setDuration(350L);
            this.K.setStartDelay(150L);
        } else {
            valueAnimator.setInterpolator(m93.f);
            this.K.setDuration(250L);
        }
        this.K.start();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void w0(boolean z, long j, TLRPC.Document document) {
        zd0 zd0Var = this.a;
        zd0Var.a = j;
        zd0Var.b = document;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        ge0 ge0Var = zd0Var.c;
        if (i == 0) {
            ge0Var.setAnimatedEmojiDrawable(null);
            this.a.c.getImageReceiver().Y(xz5.b(document), "100_100", null, null, hw3.f(document, l8c.g6, 0.2f, null), 0L, "tgs", document, 0);
        } else {
            ge0Var.setAnimatedEmojiDrawable(new rn(14, this.currentAccount, j));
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
        float f2 = ((this.d - this.c) - cn.m) * f;
        if (this.Q == 0.0f) {
            this.r.setTranslationY(f2);
            this.y.setTranslationY(f2);
        }
        this.a.setTranslationY(((-(this.d - this.c)) / 2.0f) * f);
        this.fragmentView.invalidate();
        if (z) {
            zd0 zd0Var = this.a;
            if (f > 0.5f) {
                z2 = true;
            } else {
                z2 = false;
            }
            zd0Var.setExpanded(z2);
        }
    }

    public final void y0(long j) {
        zd0 zd0Var = this.a;
        if (zd0Var == 0) {
            return;
        }
        ?? obj = new Object();
        int[] iArr = i0[0];
        obj.c = iArr[0];
        obj.d = iArr[1];
        obj.e = iArr[2];
        obj.f = iArr[3];
        zd0Var.b(obj, false);
        B0();
        zd0 zd0Var2 = this.a;
        zd0Var2.a = j;
        zd0Var2.c.setAnimatedEmojiDrawable(new rn(14, this.currentAccount, j));
        this.M.H1(obj);
        this.b.setForUser(false);
    }

    public final void z0(ke0 ke0Var) {
        de0 backgroundGradient = ke0Var.getBackgroundGradient();
        zd0 zd0Var = this.a;
        if (zd0Var == null) {
            return;
        }
        zd0Var.b(backgroundGradient, false);
        B0();
        if (ke0Var.getAnimatedEmoji() != null) {
            long h = ke0Var.getAnimatedEmoji().h();
            zd0 zd0Var2 = this.a;
            zd0Var2.a = h;
            zd0Var2.c.setAnimatedEmojiDrawable(new rn(14, this.currentAccount, h));
        }
        this.M.H1(backgroundGradient);
        this.b.setForUser(false);
    }
}
