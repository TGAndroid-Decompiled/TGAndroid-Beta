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
public final class qd0 extends e {
    public static final int[][] i0 = {new int[]{-11302949, -11562789, -10430789, -11480359}, new int[]{-11229725, -12014137, -10234219, -10819908}, new int[]{-12927610, -11158198, -3355566, -5191850}, new int[]{-8164117, -5281560, -2200166, -2525971}, new int[]{-1287263, -1350281, -1337532, -885148}, new int[]{-1419145, -1936819, -742839, -1014448}, new int[]{-1017772, -1212871, -998847, -1003446}};
    public static final int[][] j0 = {new int[]{-7035984, -9667705}, new int[]{-1334949, -6199504}, new int[]{-1525432, -4686800}, new int[]{-11117215, -12893369}, new int[]{-15000805, -16777216}, new int[]{-10588271, -12496267}, new int[]{-5344541, -7842635}, new int[]{-5278276, -7777898}, new int[]{-4036162, -7650428}, new int[]{-2459992, -5351279}, new int[]{-1678221, -5814951}, new int[]{-9659148, -10720532}, new int[]{-12149549, -13731672}, new int[]{-12350279, -13802877}, new int[]{-10046854, -13404051}, new int[]{-8276302, -11822442}, new int[]{-10760507, -13200754}, new int[]{-10496401, -13525130}, new int[]{-1668548, -2862189}, new int[]{-9706766, -10062345}, new int[]{-3838476, -10456076}, new int[]{-1324753, -11225016}, new int[]{-10046854, -13404051}, new int[]{-3492512, -7569348}, new int[]{-5394320, -9732780}, new int[]{-7039865, -9408414}, new int[]{-5202023, -7373198}, new int[]{-3701922, -6397115}, new int[]{-4427695, -6859449}, new int[]{-7379371, -9944001}};
    public FrameLayout H;
    public float I;
    public boolean J;
    public ValueAnimator K;
    public y11 L;
    public md0 M;
    public pc1 N;
    public boolean O;
    public ValueAnimator P;
    public float Q;
    public final Paint R;
    public int S;
    public boolean T;
    public dd0 U;
    public final mu5 V;
    public boolean W;
    public TextView X;
    public TextView Y;
    public final ou5 Z;
    public hd0 a;
    public int a0;
    public jd0 b;
    public final Paint b0;
    public int c;
    public d19 c0;
    public int d;
    public pta d0;
    public View e;
    public nn0 e0;
    public boolean f;
    public float f0;
    public final pp6 g0;
    public boolean h;
    public ld0 h0;
    public boolean n;
    public oje r;
    public CharSequence s;
    public SpannableStringBuilder w;
    public boolean x;
    public v61 y;

    public qd0(ou5 ou5Var, mu5 mu5Var) {
        super(null);
        this.R = new Paint();
        this.T = true;
        this.b0 = new Paint();
        this.f0 = -1.0f;
        this.g0 = new pp6(this, (byte) 7);
        this.Z = ou5Var;
        this.V = mu5Var;
    }

    public final void A0(TLRPC.VideoSize videoSize) {
        int i;
        int i2;
        int i3;
        ?? obj = new Object();
        obj.c = ro2.p(videoSize.background_colors.get(0).intValue(), 255);
        if (videoSize.background_colors.size() > 1) {
            i = ro2.p(videoSize.background_colors.get(1).intValue(), 255);
        } else {
            i = 0;
        }
        obj.d = i;
        if (videoSize.background_colors.size() > 2) {
            i2 = ro2.p(videoSize.background_colors.get(2).intValue(), 255);
        } else {
            i2 = 0;
        }
        obj.e = i2;
        if (videoSize.background_colors.size() > 3) {
            i3 = ro2.p(videoSize.background_colors.get(3).intValue(), 255);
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
            TLRPC.TL_messages_stickerSet o0 = sy6.e0(this.currentAccount).o0(tL_videoSizeStickerMarkup.stickerset, false);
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
            v61 v61Var = this.y;
            this.x = t0;
            if (t0) {
                charSequence = this.w;
            } else {
                charSequence = this.s;
            }
            v61Var.i(charSequence, true, true);
        }
    }

    public final void C0() {
        hd0 hd0Var;
        float f;
        d19 d19Var = this.c0;
        if (d19Var != null && (hd0Var = this.a) != null) {
            if (this.W) {
                f = 0.0f;
            } else {
                f = hd0Var.s.c * (1.0f - this.Q);
            }
            float f2 = 1.0f - f;
            boolean z = false;
            if (this.f0 != f2) {
                this.f0 = f2;
                if (d19Var.m != f2) {
                    d19Var.m = f2;
                    d19Var.b();
                }
                this.simpleActionBar.e0(ro2.f(f, getThemedColor(aje.A6), -1), false);
                this.simpleActionBar.i0();
            }
            pta ptaVar = this.d0;
            if (f > 0.5f) {
                z = true;
            }
            ptaVar.c(z, true);
        }
    }

    @Override
    public final View createView(Context context) {
        String M0;
        this.hasOwnBackground = true;
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(ki6.M0(2131746845, null));
        this.simpleActionBar.setTitlesAlpha(0.0f);
        this.simpleActionBar.setActionBarMenuOnItemClick(new s8(this, (byte) 6));
        mta mtaVar = this.simpleActionBar;
        mu5 mu5Var = this.V;
        if (mu5Var != null && mu5Var.c == 2) {
            M0 = ki6.M0(2131743857, null);
        } else {
            M0 = ki6.M0(2131745075, null);
        }
        pta D = mtaVar.D(1, M0, null, null);
        this.d0 = D;
        D.a(true, false);
        this.d0.c(false, false);
        this.r = new oje((byte) 2, getParentActivity(), this);
        gd0 gd0Var = new gd0(this, context);
        cke.h(aje.U6, null, gd0Var);
        this.r.setClipChildren(false);
        this.r.setClipToPadding(false);
        this.r.setPadding(0, nm.m, 0, 0);
        this.r.setOrientation(1);
        oje ojeVar = this.r;
        hd0 hd0Var = new hd0(this, getParentActivity(), gd0Var);
        this.a = hd0Var;
        ojeVar.addView(hd0Var);
        TextView textView = new TextView(getParentActivity());
        this.Y = textView;
        textView.setText(ki6.M0(2131752062, null));
        TextView textView2 = this.Y;
        int i = aje.s6;
        cke.X(textView2, i, null);
        this.Y.setTextSize(1, 14.0f);
        this.Y.setGravity(17);
        this.r.addView(this.Y, nqh.t(-1, -2, 0, 21, 10, 21, 10));
        id0 id0Var = new id0(this, getParentActivity());
        md0 md0Var = new md0(this, getParentActivity());
        this.M = md0Var;
        id0Var.addView(md0Var);
        this.r.addView(id0Var, nqh.t(-1, 48, 0, 12, 0, 12, 0));
        TextView textView3 = new TextView(getParentActivity());
        this.X = textView3;
        textView3.setText(ki6.M0(2131752054, null));
        cke.X(this.X, i, null);
        this.X.setTextSize(1, 14.0f);
        this.X.setGravity(17);
        this.r.addView(this.X, nqh.t(-1, -2, 0, 21, 18, 21, 10));
        jd0 jd0Var = new jd0(this, this, getParentActivity(), getThemedColor(aje.A6));
        this.b = jd0Var;
        jd0Var.V = true;
        jd0Var.setAnimationsEnabled(this.fragmentBeginToShow);
        this.b.setClipChildren(false);
        this.r.addView(this.b, nqh.t(-1, -1, 0, 12, 0, 12, 12));
        this.r.setClipChildren(false);
        gd0Var.addView(this.r, nqh.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 64.0f));
        View view = new View(getParentActivity());
        this.e = view;
        view.setVisibility(8);
        v61 v61Var = new v61(this.resourceProvider, context, true);
        this.y = v61Var;
        v61Var.f();
        this.y.d.r(false, false);
        byte b = this.Z.Z;
        if (b == 1) {
            this.s = ki6.M0(2131745095, null);
        } else if (b == 3) {
            this.s = ki6.M0(2131745092, null);
        } else if (b == 2) {
            this.s = ki6.M0(2131745081, null);
        } else if (mu5Var != null && mu5Var.c == 2) {
            this.s = ki6.M0(2131743857, null);
        } else {
            this.s = ki6.M0(2131745079, null);
        }
        this.s = new SpannableStringBuilder(this.s);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.s);
        spannableStringBuilder.append((CharSequence) " l");
        spannableStringBuilder.setSpan(new so2(2131232257, 0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        this.w = spannableStringBuilder;
        this.x = false;
        this.y.i(this.s, false, true);
        this.y.setOnClickListener(new j1(this, (byte) 16));
        this.H = new FrameLayout(context);
        gd0Var.addView(this.y, nqh.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f));
        gd0Var.addView(this.H, nqh.d(-1, 80.0f, 80, 8.0f, 16.0f, 8.0f, 64.0f));
        di0 baseSimpleGlass = getBaseSimpleGlass();
        d19 d19Var = new d19(this.glassEngine, baseSimpleGlass);
        this.c0 = d19Var;
        d19Var.c(1.0f);
        this.simpleActionBar.setButtonsGlass(this.c0.d);
        this.simpleActionBar.setMenuGlassStroke(false);
        baseSimpleGlass.k(gd0Var, this.simpleActionBar, this.resourceProvider);
        mta mtaVar2 = this.simpleActionBar;
        d19 d19Var2 = this.c0;
        kn0 kn0Var = d19Var2.e;
        a75 a75Var = d19Var2.f;
        mtaVar2.E0 = kn0Var;
        mtaVar2.F0 = a75Var;
        mtaVar2.setBackground(null);
        this.e0 = ksg.m(this.resourceProvider);
        this.simpleActionBar.setButtonsGlassColorProvider(this.g0);
        baseSimpleGlass.p = new cd0(this, (byte) 0);
        C0();
        gd0Var.addView(this.e, nqh.c(-1.0f, -1));
        pc1 pc1Var = new pc1(gd0Var);
        this.N = pc1Var;
        pc1Var.h = new ad0(this, (byte) 0);
        gd0Var.setClipToPadding(false);
        this.fragmentView = gd0Var;
        return gd0Var;
    }

    @Override
    public final boolean isLightStatusBar() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qd0.isLightStatusBar():boolean");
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
                String M0 = ki6.M0(2131746843, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.X = M0;
                zeVar.V = ki6.M0(2131751328, null);
                alertDialog$Builder.j(ki6.M0(2131747145, null), new bd0(this, (byte) 0));
                alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                showDialog(zeVar);
                zeVar.i();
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
    public final g0g onInsetsInternal(View view, g0g g0gVar) {
        this.a0 = g0gVar.a.f(8).d;
        return super.onInsetsInternal(view, g0gVar);
    }

    @Override
    public final void onResume() {
        super.onResume();
        nm.a3(getParentActivity(), getClassGuid());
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
        if (b6f.h(this.currentAccount).p()) {
            return false;
        }
        hd0 hd0Var = this.a;
        ld0 ld0Var = hd0Var.h;
        if ((ld0Var == null || !ld0Var.b) && !hd0Var.n) {
            return false;
        }
        return true;
    }

    public final void u0() {
        int i;
        File file;
        uu6 uu6Var;
        if (this.a.getImageReceiver() != null && this.a.getImageReceiver().B()) {
            if (t0()) {
                new u41(this.H, this.resourceProvider).Q(2131624228, 36, nm.S2(ki6.M0(2131746631, null), -1, 2, new ad0(this, (byte) 1), null)).j();
                return;
            }
            y11 y11Var = this.L;
            if (y11Var != null) {
                hd0 hd0Var = this.a;
                ld0 ld0Var = hd0Var.h;
                long j = hd0Var.a;
                TLRPC.Document document = hd0Var.b;
                qd0 qd0Var = (qd0) y11Var.c;
                boolean z = ChatAttachAlertPhotoLayout.T1;
                v22 v22Var = ((ChatAttachAlertPhotoLayout) y11Var.b).d;
                HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
                hashMap.clear();
                Bitmap createBitmap = Bitmap.createBitmap(800, 800, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                a95 a95Var = new a95();
                if (ld0Var != null) {
                    i = 0;
                    a95Var.d(ld0Var.c, ld0Var.d, ld0Var.e, ld0Var.f);
                } else {
                    i = 0;
                    int[] iArr = i0[0];
                    a95Var.d(iArr[0], iArr[1], iArr[2], iArr[3]);
                }
                a95Var.b(0.0f, 0.0f, 800.0f, 800.0f);
                canvas.drawRect(0.0f, 0.0f, 800.0f, 800.0f, a95Var.c);
                File B = og4.B(4);
                StringBuilder sb = new StringBuilder();
                byte b = 4;
                sb.append(fna.p());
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
                ImageReceiver imageReceiver = hd0Var.getImageReceiver();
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
                File file3 = new File(og4.B(4), fna.p() + "avatar_background.png");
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
                if (hd0Var.getImageReceiver().l() == null && hd0Var.getImageReceiver().x() == null) {
                    uu6Var = new uu6(0, file3.getPath(), 0, false, 0, 0);
                } else {
                    uu6Var = new uu6(0, file.getPath(), 0, false, 0, 0);
                    uu6Var.c = file3.getPath();
                    if (hd0Var.a != 0) {
                        TLRPC.TL_videoSizeEmojiMarkup tL_videoSizeEmojiMarkup = new TLRPC.TL_videoSizeEmojiMarkup();
                        tL_videoSizeEmojiMarkup.emoji_id = hd0Var.a;
                        tL_videoSizeEmojiMarkup.background_colors.add(Integer.valueOf(hd0Var.h.c));
                        int i2 = hd0Var.h.d;
                        if (i2 != 0) {
                            tL_videoSizeEmojiMarkup.background_colors.add(Integer.valueOf(i2));
                        }
                        int i3 = hd0Var.h.e;
                        if (i3 != 0) {
                            tL_videoSizeEmojiMarkup.background_colors.add(Integer.valueOf(i3));
                        }
                        int i4 = hd0Var.h.f;
                        if (i4 != 0) {
                            tL_videoSizeEmojiMarkup.background_colors.add(Integer.valueOf(i4));
                        }
                        uu6Var.S = tL_videoSizeEmojiMarkup;
                    } else if (hd0Var.b != null) {
                        TLRPC.TL_videoSizeStickerMarkup tL_videoSizeStickerMarkup = new TLRPC.TL_videoSizeStickerMarkup();
                        TLRPC.Document document2 = hd0Var.b;
                        tL_videoSizeStickerMarkup.sticker_id = document2.id;
                        tL_videoSizeStickerMarkup.stickerset = xa7.n1(document2);
                        tL_videoSizeStickerMarkup.background_colors.add(Integer.valueOf(hd0Var.h.c));
                        int i5 = hd0Var.h.d;
                        if (i5 != 0) {
                            tL_videoSizeStickerMarkup.background_colors.add(Integer.valueOf(i5));
                        }
                        int i6 = hd0Var.h.e;
                        if (i6 != 0) {
                            tL_videoSizeStickerMarkup.background_colors.add(Integer.valueOf(i6));
                        }
                        int i7 = hd0Var.h.f;
                        if (i7 != 0) {
                            tL_videoSizeStickerMarkup.background_colors.add(Integer.valueOf(i7));
                        }
                        uu6Var.S = tL_videoSizeStickerMarkup;
                    }
                    daf dafVar = new daf();
                    uu6Var.s = dafVar;
                    dafVar.o = file.getPath();
                    daf dafVar2 = uu6Var.s;
                    dafVar2.k = 800;
                    dafVar2.l = 800;
                    dafVar2.h = 800;
                    dafVar2.i = 800;
                    dafVar2.J = true;
                    dafVar2.m = -1;
                    dafVar2.u = true;
                    dafVar2.a = 0L;
                    dafVar2.d = 0.0f;
                    dafVar2.b = hd0Var.getDuration();
                    daf dafVar3 = uu6Var.s;
                    dafVar3.n = 30;
                    dafVar3.c = 0L;
                    long j2 = dafVar3.b;
                    dafVar3.q = (int) ((((float) j2) / 1000.0f) * 115200.0f);
                    dafVar3.r = j2;
                    baf bafVar = new baf();
                    bafVar.a = (byte) 0;
                    if (document == null) {
                        document = cn.e(b6f.w0, j);
                    }
                    if (document != null) {
                        bafVar.q = 560;
                        bafVar.r = 560;
                        bafVar.f = 0.7f;
                        bafVar.g = 0.7f;
                        bafVar.c = 0.15f;
                        bafVar.d = 0.15f;
                        bafVar.B = document;
                        bafVar.C = null;
                        og4.I(b6f.w0);
                        bafVar.j = og4.M(document, null, true, true).getAbsolutePath();
                        bafVar.s = 0.13f;
                        if (xa7.V2(document, true) || xa7.b5(document)) {
                            boolean V2 = xa7.V2(document, true);
                            byte b2 = bafVar.b;
                            if (V2) {
                                b = 1;
                            }
                            bafVar.b = (byte) (b2 | b);
                        }
                        if (xa7.O4(document)) {
                            bafVar.l = -1;
                            bafVar.b = (byte) (bafVar.b | 8);
                        }
                        uu6Var.s.H = new ArrayList();
                        uu6Var.s.H.add(bafVar);
                    }
                }
                hashMap.put(-1, uu6Var);
                ChatAttachAlertPhotoLayout.W1.add(-1);
                v22Var.g3.r1(7, true, false, 0, 0, 0L, v22Var.w0(), false, 0L);
                if (!qd0Var.T) {
                    e eVar = v22Var.n1;
                    if (eVar != null) {
                        eVar.removeSelfFromStack();
                    }
                    qd0Var.finishFragment();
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
            yv7.e().k(yv7.A4, new Object[0]);
        }
        this.K.addUpdateListener(new e40(this, z2, (byte) 1));
        this.K.addListener(new x5(this, z, z2, (byte) 2));
        ValueAnimator valueAnimator = this.K;
        if (z3) {
            valueAnimator.setInterpolator(h63.h);
            this.K.setDuration(350L);
            this.K.setStartDelay(150L);
        } else {
            valueAnimator.setInterpolator(h63.f);
            this.K.setDuration(250L);
        }
        this.K.start();
    }

    public final void w0(boolean z, long j, TLRPC.Document document) {
        hd0 hd0Var = this.a;
        hd0Var.a = j;
        hd0Var.b = document;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        od0 od0Var = hd0Var.c;
        if (i == 0) {
            od0Var.setAnimatedEmojiDrawable(null);
            this.a.c.getImageReceiver().X(yt5.b(document), "100_100", null, null, at3.f(document, aje.g6, 0.2f, null), 0L, "tgs", document, 0);
        } else {
            od0Var.setAnimatedEmojiDrawable(new cn(14, this.currentAccount, j));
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
        float f2 = ((this.d - this.c) - nm.m) * f;
        if (this.Q == 0.0f) {
            this.r.setTranslationY(f2);
            this.y.setTranslationY(f2);
        }
        this.a.setTranslationY(((-(this.d - this.c)) / 2.0f) * f);
        this.fragmentView.invalidate();
        if (z) {
            hd0 hd0Var = this.a;
            if (f > 0.5f) {
                z2 = true;
            } else {
                z2 = false;
            }
            hd0Var.setExpanded(z2);
        }
    }

    public final void y0(long j) {
        hd0 hd0Var = this.a;
        if (hd0Var == 0) {
            return;
        }
        ?? obj = new Object();
        int[] iArr = i0[0];
        obj.c = iArr[0];
        obj.d = iArr[1];
        obj.e = iArr[2];
        obj.f = iArr[3];
        hd0Var.b(obj, false);
        B0();
        hd0 hd0Var2 = this.a;
        hd0Var2.a = j;
        hd0Var2.c.setAnimatedEmojiDrawable(new cn(14, this.currentAccount, j));
        this.M.I1(obj);
        this.b.setForUser(false);
    }

    public final void z0(rd0 rd0Var) {
        ld0 backgroundGradient = rd0Var.getBackgroundGradient();
        hd0 hd0Var = this.a;
        if (hd0Var == null) {
            return;
        }
        hd0Var.b(backgroundGradient, false);
        B0();
        if (rd0Var.getAnimatedEmoji() != null) {
            long h = rd0Var.getAnimatedEmoji().h();
            hd0 hd0Var2 = this.a;
            hd0Var2.a = h;
            hd0Var2.c.setAnimatedEmojiDrawable(new cn(14, this.currentAccount, h));
        }
        this.M.I1(backgroundGradient);
        this.b.setForUser(false);
    }
}
