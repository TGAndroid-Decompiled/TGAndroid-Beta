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
public final class id0 extends e {
    public static final int[][] i0 = {new int[]{-11302949, -11562789, -10430789, -11480359}, new int[]{-11229725, -12014137, -10234219, -10819908}, new int[]{-12927610, -11158198, -3355566, -5191850}, new int[]{-8164117, -5281560, -2200166, -2525971}, new int[]{-1287263, -1350281, -1337532, -885148}, new int[]{-1419145, -1936819, -742839, -1014448}, new int[]{-1017772, -1212871, -998847, -1003446}};
    public static final int[][] j0 = {new int[]{-7035984, -9667705}, new int[]{-1334949, -6199504}, new int[]{-1525432, -4686800}, new int[]{-11117215, -12893369}, new int[]{-15000805, -16777216}, new int[]{-10588271, -12496267}, new int[]{-5344541, -7842635}, new int[]{-5278276, -7777898}, new int[]{-4036162, -7650428}, new int[]{-2459992, -5351279}, new int[]{-1678221, -5814951}, new int[]{-9659148, -10720532}, new int[]{-12149549, -13731672}, new int[]{-12350279, -13802877}, new int[]{-10046854, -13404051}, new int[]{-8276302, -11822442}, new int[]{-10760507, -13200754}, new int[]{-10496401, -13525130}, new int[]{-1668548, -2862189}, new int[]{-9706766, -10062345}, new int[]{-3838476, -10456076}, new int[]{-1324753, -11225016}, new int[]{-10046854, -13404051}, new int[]{-3492512, -7569348}, new int[]{-5394320, -9732780}, new int[]{-7039865, -9408414}, new int[]{-5202023, -7373198}, new int[]{-3701922, -6397115}, new int[]{-4427695, -6859449}, new int[]{-7379371, -9944001}};
    public FrameLayout H;
    public float I;
    public boolean J;
    public ValueAnimator K;
    public g21 L;
    public ed0 M;
    public ed1 N;
    public boolean O;
    public ValueAnimator P;
    public float Q;
    public final Paint R;
    public int S;
    public boolean T;
    public vc0 U;
    public final dz5 V;
    public boolean W;
    public TextView X;
    public TextView Y;
    public final fz5 Z;
    public zc0 a;
    public int a0;
    public bd0 b;
    public final Paint b0;
    public int c;
    public q89 c0;
    public int d;
    public c3b d0;
    public View e;
    public nn0 e0;
    public boolean f;
    public float f0;
    public final ha5 g0;
    public boolean h;
    public dd0 h0;
    public boolean n;
    public y6c r;
    public CharSequence s;
    public SpannableStringBuilder w;
    public boolean x;
    public f71 y;

    public id0(fz5 fz5Var, dz5 dz5Var) {
        super(null);
        this.R = new Paint();
        this.T = true;
        this.b0 = new Paint();
        this.f0 = -1.0f;
        this.g0 = new ha5(this);
        this.Z = fz5Var;
        this.V = dz5Var;
    }

    public final void A0(TLRPC.VideoSize videoSize) {
        int i;
        int i2;
        int i3;
        ?? obj = new Object();
        obj.c = lq2.o(videoSize.background_colors.get(0).intValue(), 255);
        if (videoSize.background_colors.size() > 1) {
            i = lq2.o(videoSize.background_colors.get(1).intValue(), 255);
        } else {
            i = 0;
        }
        obj.d = i;
        if (videoSize.background_colors.size() > 2) {
            i2 = lq2.o(videoSize.background_colors.get(2).intValue(), 255);
        } else {
            i2 = 0;
        }
        obj.e = i2;
        if (videoSize.background_colors.size() > 3) {
            i3 = lq2.o(videoSize.background_colors.get(3).intValue(), 255);
        } else {
            i3 = 0;
        }
        obj.f = i3;
        this.a.b(obj, false);
        B0();
        TLRPC.Document document = null;
        if (videoSize instanceof TLRPC.TL_videoSizeEmojiMarkup) {
            v0(false, ((TLRPC.TL_videoSizeEmojiMarkup) videoSize).emoji_id, null);
        } else {
            TLRPC.TL_videoSizeStickerMarkup tL_videoSizeStickerMarkup = new TLRPC.TL_videoSizeStickerMarkup();
            TLRPC.TL_messages_stickerSet n0 = l47.d0(this.currentAccount).n0(tL_videoSizeStickerMarkup.stickerset, false);
            if (n0 != null) {
                for (int i4 = 0; i4 < n0.documents.size(); i4++) {
                    if (n0.documents.get(i4).id == tL_videoSizeStickerMarkup.sticker_id) {
                        document = n0.documents.get(i4);
                    }
                }
            }
            v0(false, 0L, document);
        }
        this.M.G1(obj);
        this.b.setForUser(true);
    }

    public final void B0() {
        CharSequence charSequence;
        boolean s0 = s0();
        if (this.x != s0) {
            f71 f71Var = this.y;
            this.x = s0;
            if (s0) {
                charSequence = this.w;
            } else {
                charSequence = this.s;
            }
            f71Var.i(charSequence, true, true);
        }
    }

    public final void C0() {
        zc0 zc0Var;
        float f;
        q89 q89Var = this.c0;
        if (q89Var != null && (zc0Var = this.a) != null) {
            if (this.W) {
                f = 0.0f;
            } else {
                f = zc0Var.s.c * (1.0f - this.Q);
            }
            float f2 = 1.0f - f;
            boolean z = false;
            if (this.f0 != f2) {
                this.f0 = f2;
                if (q89Var.n != f2) {
                    q89Var.n = f2;
                    q89Var.b();
                }
                this.simpleActionBar.b0(lq2.f(f, getThemedColor(j6c.A6), -1), false);
                this.simpleActionBar.f0();
            }
            c3b c3bVar = this.d0;
            if (f > 0.5f) {
                z = true;
            }
            c3bVar.c(z, true);
        }
    }

    @Override
    public final View createView(Context context) {
        String M0;
        this.hasOwnBackground = true;
        this.simpleActionBar.setBackButtonImage(2131231248);
        this.simpleActionBar.setTitle(on6.M0(2131746886, null));
        this.simpleActionBar.setTitlesAlpha(0.0f);
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 6));
        z2b z2bVar = this.simpleActionBar;
        dz5 dz5Var = this.V;
        if (dz5Var != null && dz5Var.c == 2) {
            M0 = on6.M0(2131743928, null);
        } else {
            M0 = on6.M0(2131745117, null);
        }
        c3b B = z2bVar.B(1, M0, null, null);
        this.d0 = B;
        B.a(true, false);
        this.d0.c(false, false);
        this.r = new y6c((byte) 2, getParentActivity(), this);
        yc0 yc0Var = new yc0(this, context);
        m7c.h(j6c.U6, null, yc0Var);
        this.r.setClipChildren(false);
        this.r.setClipToPadding(false);
        this.r.setPadding(0, cm.m, 0, 0);
        this.r.setOrientation(1);
        y6c y6cVar = this.r;
        zc0 zc0Var = new zc0(this, getParentActivity(), yc0Var);
        this.a = zc0Var;
        y6cVar.addView(zc0Var);
        TextView textView = new TextView(getParentActivity());
        this.Y = textView;
        textView.setText(on6.M0(2131752098, null));
        TextView textView2 = this.Y;
        int i = j6c.s6;
        m7c.X(textView2, i, null);
        this.Y.setTextSize(1, 14.0f);
        this.Y.setGravity(17);
        this.r.addView(this.Y, zdf.t(-1, -2, 0, 21, 10, 21, 10));
        ad0 ad0Var = new ad0(this, getParentActivity());
        ed0 ed0Var = new ed0(this, getParentActivity());
        this.M = ed0Var;
        ad0Var.addView(ed0Var);
        this.r.addView(ad0Var, zdf.t(-1, 48, 0, 12, 0, 12, 0));
        TextView textView3 = new TextView(getParentActivity());
        this.X = textView3;
        textView3.setText(on6.M0(2131752090, null));
        m7c.X(this.X, i, null);
        this.X.setTextSize(1, 14.0f);
        this.X.setGravity(17);
        this.r.addView(this.X, zdf.t(-1, -2, 0, 21, 18, 21, 10));
        bd0 bd0Var = new bd0(this, this, getParentActivity(), getThemedColor(j6c.A6));
        this.b = bd0Var;
        bd0Var.V = true;
        bd0Var.setAnimationsEnabled(this.fragmentBeginToShow);
        this.b.setClipChildren(false);
        this.r.addView(this.b, zdf.t(-1, -1, 0, 12, 0, 12, 12));
        this.r.setClipChildren(false);
        yc0Var.addView(this.r, zdf.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 64.0f));
        View view = new View(getParentActivity());
        this.e = view;
        view.setVisibility(8);
        f71 f71Var = new f71(this.resourceProvider, context, true);
        this.y = f71Var;
        f71Var.f();
        this.y.d.r(false, false);
        byte b = this.Z.Z;
        if (b == 1) {
            this.s = on6.M0(2131745137, null);
        } else if (b == 3) {
            this.s = on6.M0(2131745134, null);
        } else if (b == 2) {
            this.s = on6.M0(2131745123, null);
        } else if (dz5Var != null && dz5Var.c == 2) {
            this.s = on6.M0(2131743928, null);
        } else {
            this.s = on6.M0(2131745121, null);
        }
        this.s = new SpannableStringBuilder(this.s);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.s);
        spannableStringBuilder.append((CharSequence) " l");
        spannableStringBuilder.setSpan(new mq2(2131232256, 0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        this.w = spannableStringBuilder;
        this.x = false;
        this.y.i(this.s, false, true);
        this.y.setOnClickListener(new j1(this, (byte) 15));
        this.H = new FrameLayout(context);
        yc0Var.addView(this.y, zdf.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f));
        yc0Var.addView(this.H, zdf.d(-1, 80.0f, 80, 8.0f, 16.0f, 8.0f, 64.0f));
        zh0 baseSimpleGlass = getBaseSimpleGlass();
        q89 q89Var = new q89(this.glassEngine, baseSimpleGlass);
        this.c0 = q89Var;
        q89Var.c(1.0f);
        this.simpleActionBar.setButtonsGlass(this.c0.d);
        this.simpleActionBar.setMenuGlassStroke(false);
        baseSimpleGlass.k(yc0Var, this.simpleActionBar, this.resourceProvider);
        z2b z2bVar2 = this.simpleActionBar;
        q89 q89Var2 = this.c0;
        jn0 jn0Var = q89Var2.e;
        z95 z95Var = q89Var2.f;
        z2bVar2.E0 = jn0Var;
        z2bVar2.F0 = z95Var;
        z2bVar2.setBackground(null);
        this.e0 = pfe.l(this.resourceProvider);
        this.simpleActionBar.setButtonsGlassColorProvider(this.g0);
        baseSimpleGlass.p = new uc0(this, (byte) 0);
        C0();
        yc0Var.addView(this.e, zdf.c(-1.0f, -1));
        ed1 ed1Var = new ed1(yc0Var);
        this.N = ed1Var;
        ed1Var.h = new sc0(this, (byte) 0);
        yc0Var.setClipToPadding(false);
        this.fragmentView = yc0Var;
        return yc0Var;
    }

    @Override
    public final boolean isLightStatusBar() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.id0.isLightStatusBar():boolean");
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
                String M0 = on6.M0(2131746884, null);
                ee eeVar = alertDialog$Builder.a;
                eeVar.X = M0;
                eeVar.V = on6.M0(2131751364, null);
                alertDialog$Builder.j(on6.M0(2131747186, null), new tc0(this, (byte) 0));
                alertDialog$Builder.g(on6.M0(2131752564, null), null);
                showDialog(eeVar);
                eeVar.i();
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
    public final cod onInsetsInternal(View view, cod codVar) {
        this.a0 = codVar.a.f(8).d;
        return super.onInsetsInternal(view, codVar);
    }

    @Override
    public final void onResume() {
        super.onResume();
        cm.Y2(getParentActivity(), getClassGuid());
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
        if (ztc.h(this.currentAccount).p()) {
            return false;
        }
        zc0 zc0Var = this.a;
        dd0 dd0Var = zc0Var.h;
        if ((dd0Var == null || !dd0Var.b) && !zc0Var.n) {
            return false;
        }
        return true;
    }

    public final void t0() {
        int i;
        File file;
        p07 p07Var;
        if (this.a.getImageReceiver() != null && this.a.getImageReceiver().B()) {
            if (s0()) {
                new d51(this.H, this.resourceProvider).Q(2131624227, 36, cm.Q2(on6.M0(2131746673, null), -1, 2, new sc0(this, (byte) 1), null)).j();
                return;
            }
            g21 g21Var = this.L;
            if (g21Var != null) {
                zc0 zc0Var = this.a;
                dd0 dd0Var = zc0Var.h;
                long j = zc0Var.a;
                TLRPC.Document document = zc0Var.b;
                id0 id0Var = (id0) g21Var.c;
                boolean z = ChatAttachAlertPhotoLayout.T1;
                d42 d42Var = ((ChatAttachAlertPhotoLayout) g21Var.b).d;
                HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
                hashMap.clear();
                Bitmap createBitmap = Bitmap.createBitmap(800, 800, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                ac5 ac5Var = new ac5();
                if (dd0Var != null) {
                    i = 0;
                    ac5Var.d(dd0Var.c, dd0Var.d, dd0Var.e, dd0Var.f);
                } else {
                    i = 0;
                    int[] iArr = i0[0];
                    ac5Var.d(iArr[0], iArr[1], iArr[2], iArr[3]);
                }
                ac5Var.b(0.0f, 0.0f, 800.0f, 800.0f);
                canvas.drawRect(0.0f, 0.0f, 800.0f, 800.0f, ac5Var.c);
                File A = kj4.A(4);
                StringBuilder sb = new StringBuilder();
                byte b = 4;
                sb.append(hwa.p());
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
                ImageReceiver imageReceiver = zc0Var.getImageReceiver();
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
                File file3 = new File(kj4.A(4), hwa.p() + "avatar_background.png");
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
                if (zc0Var.getImageReceiver().l() == null && zc0Var.getImageReceiver().x() == null) {
                    p07Var = new p07(0, file3.getPath(), 0, false, 0, 0);
                } else {
                    p07Var = new p07(0, file.getPath(), 0, false, 0, 0);
                    p07Var.c = file3.getPath();
                    if (zc0Var.a != 0) {
                        TLRPC.TL_videoSizeEmojiMarkup tL_videoSizeEmojiMarkup = new TLRPC.TL_videoSizeEmojiMarkup();
                        tL_videoSizeEmojiMarkup.emoji_id = zc0Var.a;
                        tL_videoSizeEmojiMarkup.background_colors.add(Integer.valueOf(zc0Var.h.c));
                        int i2 = zc0Var.h.d;
                        if (i2 != 0) {
                            tL_videoSizeEmojiMarkup.background_colors.add(Integer.valueOf(i2));
                        }
                        int i3 = zc0Var.h.e;
                        if (i3 != 0) {
                            tL_videoSizeEmojiMarkup.background_colors.add(Integer.valueOf(i3));
                        }
                        int i4 = zc0Var.h.f;
                        if (i4 != 0) {
                            tL_videoSizeEmojiMarkup.background_colors.add(Integer.valueOf(i4));
                        }
                        p07Var.S = tL_videoSizeEmojiMarkup;
                    } else if (zc0Var.b != null) {
                        TLRPC.TL_videoSizeStickerMarkup tL_videoSizeStickerMarkup = new TLRPC.TL_videoSizeStickerMarkup();
                        TLRPC.Document document2 = zc0Var.b;
                        tL_videoSizeStickerMarkup.sticker_id = document2.id;
                        tL_videoSizeStickerMarkup.stickerset = ug7.j1(document2);
                        tL_videoSizeStickerMarkup.background_colors.add(Integer.valueOf(zc0Var.h.c));
                        int i5 = zc0Var.h.d;
                        if (i5 != 0) {
                            tL_videoSizeStickerMarkup.background_colors.add(Integer.valueOf(i5));
                        }
                        int i6 = zc0Var.h.e;
                        if (i6 != 0) {
                            tL_videoSizeStickerMarkup.background_colors.add(Integer.valueOf(i6));
                        }
                        int i7 = zc0Var.h.f;
                        if (i7 != 0) {
                            tL_videoSizeStickerMarkup.background_colors.add(Integer.valueOf(i7));
                        }
                        p07Var.S = tL_videoSizeStickerMarkup;
                    }
                    byc bycVar = new byc();
                    p07Var.s = bycVar;
                    bycVar.o = file.getPath();
                    byc bycVar2 = p07Var.s;
                    bycVar2.k = 800;
                    bycVar2.l = 800;
                    bycVar2.h = 800;
                    bycVar2.i = 800;
                    bycVar2.J = true;
                    bycVar2.m = -1;
                    bycVar2.u = true;
                    bycVar2.a = 0L;
                    bycVar2.d = 0.0f;
                    bycVar2.b = zc0Var.getDuration();
                    byc bycVar3 = p07Var.s;
                    bycVar3.n = 30;
                    bycVar3.c = 0L;
                    long j2 = bycVar3.b;
                    bycVar3.q = (int) ((((float) j2) / 1000.0f) * 115200.0f);
                    bycVar3.r = j2;
                    zxc zxcVar = new zxc();
                    zxcVar.a = (byte) 0;
                    if (document == null) {
                        document = rm.e(ztc.w0, j);
                    }
                    if (document != null) {
                        zxcVar.q = 560;
                        zxcVar.r = 560;
                        zxcVar.f = 0.7f;
                        zxcVar.g = 0.7f;
                        zxcVar.c = 0.15f;
                        zxcVar.d = 0.15f;
                        zxcVar.B = document;
                        zxcVar.C = null;
                        kj4.H(ztc.w0);
                        zxcVar.j = kj4.L(document, null, true, true).getAbsolutePath();
                        zxcVar.s = 0.13f;
                        if (ug7.P2(document, true) || ug7.T4(document)) {
                            boolean P2 = ug7.P2(document, true);
                            byte b2 = zxcVar.b;
                            if (P2) {
                                b = 1;
                            }
                            zxcVar.b = (byte) (b2 | b);
                        }
                        if (ug7.G4(document)) {
                            zxcVar.l = -1;
                            zxcVar.b = (byte) (zxcVar.b | 8);
                        }
                        p07Var.s.H = new ArrayList();
                        p07Var.s.H.add(zxcVar);
                    }
                }
                hashMap.put(-1, p07Var);
                ChatAttachAlertPhotoLayout.W1.add(-1);
                d42Var.g3.G0(7, true, false, 0, 0, 0L, d42Var.v0(), false, 0L);
                if (!id0Var.T) {
                    e eVar = d42Var.n1;
                    if (eVar != null) {
                        eVar.removeSelfFromStack();
                    }
                    id0Var.finishFragment();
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
            v18.e().k(v18.w4, new Object[0]);
        }
        this.K.addUpdateListener(new u30((byte) 1, this, z2));
        this.K.addListener(new y5(this, z, z2, (byte) 2));
        ValueAnimator valueAnimator = this.K;
        if (z3) {
            valueAnimator.setInterpolator(i83.h);
            this.K.setDuration(350L);
            this.K.setStartDelay(150L);
        } else {
            valueAnimator.setInterpolator(i83.f);
            this.K.setDuration(250L);
        }
        this.K.start();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(boolean z, long j, TLRPC.Document document) {
        zc0 zc0Var = this.a;
        zc0Var.a = j;
        zc0Var.b = document;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        gd0 gd0Var = zc0Var.c;
        if (i == 0) {
            gd0Var.setAnimatedEmojiDrawable(null);
            this.a.c.getImageReceiver().Y(qy5.b(document), "100_100", null, null, av3.f(document, j6c.g6, 0.2f, null), 0L, "tgs", document, 0);
        } else {
            gd0Var.setAnimatedEmojiDrawable(new rm(14, this.currentAccount, j));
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

    public final void w0(boolean z, float f) {
        boolean z2;
        this.I = f;
        float f2 = ((this.d - this.c) - cm.m) * f;
        if (this.Q == 0.0f) {
            this.r.setTranslationY(f2);
            this.y.setTranslationY(f2);
        }
        this.a.setTranslationY(((-(this.d - this.c)) / 2.0f) * f);
        this.fragmentView.invalidate();
        if (z) {
            zc0 zc0Var = this.a;
            if (f > 0.5f) {
                z2 = true;
            } else {
                z2 = false;
            }
            zc0Var.setExpanded(z2);
        }
    }

    public final void x0(long j) {
        zc0 zc0Var = this.a;
        if (zc0Var == 0) {
            return;
        }
        ?? obj = new Object();
        int[] iArr = i0[0];
        obj.c = iArr[0];
        obj.d = iArr[1];
        obj.e = iArr[2];
        obj.f = iArr[3];
        zc0Var.b(obj, false);
        B0();
        zc0 zc0Var2 = this.a;
        zc0Var2.a = j;
        zc0Var2.c.setAnimatedEmojiDrawable(new rm(14, this.currentAccount, j));
        this.M.G1(obj);
        this.b.setForUser(false);
    }

    public final void y0(kd0 kd0Var) {
        dd0 backgroundGradient = kd0Var.getBackgroundGradient();
        zc0 zc0Var = this.a;
        if (zc0Var == null) {
            return;
        }
        zc0Var.b(backgroundGradient, false);
        B0();
        if (kd0Var.getAnimatedEmoji() != null) {
            long h = kd0Var.getAnimatedEmoji().h();
            zc0 zc0Var2 = this.a;
            zc0Var2.a = h;
            zc0Var2.c.setAnimatedEmojiDrawable(new rm(14, this.currentAccount, h));
        }
        this.M.G1(backgroundGradient);
        this.b.setForUser(false);
    }
}
