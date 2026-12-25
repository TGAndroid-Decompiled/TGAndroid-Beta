package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.AccelerateInterpolator;
import android.widget.FrameLayout;
import java.io.File;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;
import org.telegram.ui.PhotoViewer;
public final class r13 extends FrameLayout implements ex3 {
    public int H;
    public StaticLayout I;
    public final int J;
    public StaticLayout K;
    public final int L;
    public StaticLayout M;
    public TLRPC.BotInlineResult N;
    public TLRPC.User O;
    public TLRPC.Document P;
    public int Q;
    public TLRPC.Photo R;
    public TLRPC.PhotoSize S;
    public byte T;
    public boolean U;
    public qh7 V;
    public AnimatorSet W;
    public final ImageReceiver a;
    public final Paint a0;
    public boolean b;
    public final int b0;
    public final uf6 c;
    public int c0;
    public final int d;
    public final RadialProgress2 d0;
    public Object e;
    public boolean e0;
    public final z6c f;
    public final dl2 f0;
    public q13 g0;
    public zmd h;
    public t71 h0;
    public boolean i0;
    public String j0;
    public boolean k0;
    public float l0;
    public final n40 m0;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    static {
        new AccelerateInterpolator(0.5f);
    }

    public r13(z6c z6cVar, Context context, boolean z) {
        super(context);
        int i = yuc.w0;
        this.d = i;
        this.J = cn.M(7.0f);
        this.L = cn.M(27.0f);
        this.l0 = 1.0f;
        this.m0 = new n40(this, (byte) 2);
        this.f = z6cVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.a = imageReceiver;
        imageReceiver.C1 = true;
        imageReceiver.l0(1);
        imageReceiver.z0 = true;
        this.c = new uf6(0, z6cVar);
        this.d0 = new RadialProgress2(this, null);
        this.b0 = gx3.q(i).k();
        setFocusable(true);
        if (z) {
            Paint paint = new Paint();
            this.a0 = paint;
            int i2 = d7c.ui;
            paint.setColor(d7c.u0(i2, z6cVar));
            dl2 dl2Var = new dl2(21, z6cVar, context);
            this.f0 = dl2Var;
            dl2Var.setVisibility(4);
            dl2Var.b(-1, i2, d7c.e7);
            dl2Var.setDrawUnchecked(false);
            dl2Var.setDrawBackgroundAsArc(1);
            addView(dl2Var, eff.d(24, 24.0f, 53, 0.0f, 1.0f, 1.0f, 0.0f));
        }
        setWillNotDraw(false);
    }

    private int getIconForCurrentState() {
        byte b = this.T;
        RadialProgress2 radialProgress2 = this.d0;
        if (b != 3 && b != 5) {
            radialProgress2.f(d7c.We, d7c.Xe, d7c.Ye, d7c.Ze);
            if (this.c0 != 1) {
                return 4;
            }
            return 10;
        }
        radialProgress2.f(d7c.Te, d7c.Ue, d7c.fd, d7c.gd);
        int i = this.c0;
        if (i == 1) {
            return 1;
        }
        if (i == 2) {
            return 2;
        }
        if (i == 4) {
            return 3;
        }
        return 0;
    }

    @Override
    public final void G(boolean z) {
        f(true, z);
    }

    @Override
    public final void S(String str) {
        this.k0 = true;
        this.d0.n(true, 1.0f);
        f(false, true);
    }

    public final void a() {
        int i;
        byte b = this.T;
        if (b == 3 || b == 5) {
            int i2 = this.c0;
            RadialProgress2 radialProgress2 = this.d0;
            if (i2 == 0) {
                if (MediaController.x().Q(this.V)) {
                    this.c0 = 1;
                    radialProgress2.setIcon(getIconForCurrentState(), false, true);
                    invalidate();
                }
            } else if (i2 == 1) {
                if (MediaController.x().P(this.V, true)) {
                    this.c0 = 0;
                    radialProgress2.setIcon(getIconForCurrentState(), false, true);
                    invalidate();
                }
            } else {
                int i3 = this.d;
                if (i2 == 2) {
                    radialProgress2.n(false, 0.0f);
                    if (this.P != null) {
                        mk4.I(i3).a0(this.P, this.N, 1, 0);
                    } else if (this.N.content instanceof TLRPC.TL_webDocument) {
                        i = 4;
                        mk4.I(i3).Z(null, null, bkd.c(this.N.content), null, null, null, null, 0L, 3, 1);
                        this.c0 = i;
                        radialProgress2.setIcon(getIconForCurrentState(), false, true);
                        invalidate();
                    }
                    i = 4;
                    this.c0 = i;
                    radialProgress2.setIcon(getIconForCurrentState(), false, true);
                    invalidate();
                } else if (i2 == 4) {
                    if (this.P != null) {
                        mk4.I(i3).g(this.P);
                    } else if (this.N.content instanceof TLRPC.TL_webDocument) {
                        mk4.I(i3).e(null, null, bkd.c(this.N.content), null, null, null);
                    }
                    this.c0 = 2;
                    radialProgress2.setIcon(getIconForCurrentState(), false, true);
                    invalidate();
                }
            }
        }
    }

    public final void b() {
        String str;
        String str2;
        this.V = null;
        this.T = (byte) 0;
        TLRPC.Document document = this.P;
        if (document != null) {
            if (qh7.E3(document, false)) {
                this.T = (byte) 2;
            } else if (!qh7.F4(this.P) && !qh7.U2(this.P, true)) {
                if (qh7.V3(this.P)) {
                    this.T = (byte) 5;
                } else if (qh7.c5(this.P)) {
                    this.T = (byte) 3;
                }
            } else {
                this.T = (byte) 6;
            }
        } else {
            TLRPC.BotInlineResult botInlineResult = this.N;
            if (botInlineResult != null) {
                if (botInlineResult.photo != null) {
                    this.T = (byte) 7;
                } else if (botInlineResult.type.equals("audio")) {
                    this.T = (byte) 5;
                } else if (this.N.type.equals("voice")) {
                    this.T = (byte) 3;
                }
            }
        }
        byte b = this.T;
        if (b != 3 && b != 5) {
            return;
        }
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.out = true;
        tL_message.id = -Utilities.b.nextInt();
        tL_message.peer_id = new TLRPC.TL_peerUser();
        TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
        tL_message.from_id = tL_peerUser;
        TLRPC.Peer peer = tL_message.peer_id;
        int i = this.d;
        long e = yuc.h(i).e();
        tL_peerUser.user_id = e;
        peer.user_id = e;
        tL_message.date = (int) (System.currentTimeMillis() / 1000);
        String str3 = "";
        tL_message.message = "";
        TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
        tL_message.media = tL_messageMediaDocument;
        tL_messageMediaDocument.flags |= 3;
        tL_messageMediaDocument.document = new TLRPC.TL_document();
        TLRPC.MessageMedia messageMedia = tL_message.media;
        messageMedia.document.file_reference = new byte[0];
        tL_message.flags |= 768;
        TLRPC.Document document2 = this.P;
        if (document2 != null) {
            messageMedia.document = document2;
            tL_message.attachPath = "";
        } else {
            String str4 = this.N.content.url;
            String str5 = "ogg";
            if (this.T != 5) {
                str = "ogg";
            } else {
                str = "mp3";
            }
            String x = sz5.x(str4, str);
            TLRPC.Document document3 = tL_message.media.document;
            document3.id = 0L;
            document3.access_hash = 0L;
            document3.date = tL_message.date;
            document3.mime_type = y50.i("audio/", x);
            TLRPC.Document document4 = tL_message.media.document;
            document4.size = 0L;
            document4.dc_id = 0;
            TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
            tL_documentAttributeAudio.duration = qh7.j1(this.N);
            TLRPC.BotInlineResult botInlineResult2 = this.N;
            String str6 = botInlineResult2.title;
            if (str6 == null) {
                str6 = "";
            }
            tL_documentAttributeAudio.title = str6;
            String str7 = botInlineResult2.description;
            if (str7 != null) {
                str3 = str7;
            }
            tL_documentAttributeAudio.performer = str3;
            tL_documentAttributeAudio.flags |= 3;
            if (this.T == 3) {
                tL_documentAttributeAudio.voice = true;
            }
            tL_message.media.document.attributes.add(tL_documentAttributeAudio);
            TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
            StringBuilder sb = new StringBuilder();
            sb.append(Utilities.a(this.N.content.url));
            sb.append(".");
            String str8 = this.N.content.url;
            if (this.T != 5) {
                str2 = "ogg";
            } else {
                str2 = "mp3";
            }
            sb.append(sz5.x(str8, str2));
            tL_documentAttributeFilename.file_name = sb.toString();
            tL_message.media.document.attributes.add(tL_documentAttributeFilename);
            File B = mk4.B(4);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(Utilities.a(this.N.content.url));
            sb2.append(".");
            String str9 = this.N.content.url;
            if (this.T == 5) {
                str5 = "mp3";
            }
            sb2.append(sz5.x(str9, str5));
            tL_message.attachPath = new File(B, sb2.toString()).getAbsolutePath();
        }
        this.V = new qh7(i, tL_message, false, true);
    }

    public final void c(boolean z, boolean z2) {
        dl2 dl2Var = this.f0;
        if (dl2Var == null) {
            return;
        }
        if (dl2Var.getVisibility() != 0) {
            dl2Var.setVisibility(0);
        }
        dl2Var.a(z, z2);
        AnimatorSet animatorSet = this.W;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.W = null;
        }
        float f = 1.0f;
        if (z2) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.W = animatorSet2;
            if (z) {
                f = 0.81f;
            }
            animatorSet2.playTogether(ObjectAnimator.ofFloat(this, this.m0, f));
            this.W.setDuration(200L);
            this.W.addListener(new a8((byte) 24, this, z));
            this.W.start();
            return;
        }
        if (z) {
            f = 0.85f;
        }
        this.l0 = f;
        invalidate();
    }

    public final void d(int i, Object obj, TLRPC.Document document) {
        this.n = false;
        this.s = false;
        this.Q = i;
        this.N = null;
        this.e = obj;
        this.P = document;
        this.R = null;
        this.U = true;
        this.y = true;
        b();
        this.T = (byte) 2;
        requestLayout();
        this.j0 = null;
        this.k0 = false;
        this.i0 = false;
        f(false, false);
    }

    public final void e(TLRPC.BotInlineResult botInlineResult, TLRPC.User user, boolean z, boolean z2, boolean z3, boolean z4) {
        zmd zmdVar;
        this.n = z2;
        this.s = z3;
        this.O = user;
        this.N = botInlineResult;
        this.e = botInlineResult;
        if (botInlineResult != null) {
            this.P = botInlineResult.document;
            this.R = botInlineResult.photo;
        } else {
            this.P = null;
            this.R = null;
        }
        this.U = z;
        this.y = z4;
        zmd zmdVar2 = this.h;
        if (zmdVar2 != null && zmdVar2.r) {
            zmdVar2.r = false;
            zmdVar2.h.q(false);
            zmdVar2.h.r();
            gnd.r(zmdVar2.c);
        }
        if (botInlineResult != null && (botInlineResult.send_message instanceof TLRPC.TL_botInlineMessageWidget)) {
            zmdVar = new zmd(this, this.d, botInlineResult, this.f);
        } else {
            zmdVar = null;
        }
        this.h = zmdVar;
        b();
        if (z4) {
            this.T = (byte) 2;
        }
        requestLayout();
        this.j0 = null;
        this.k0 = false;
        this.i0 = false;
        f(false, false);
    }

    public final void f(boolean z, boolean z2) {
        boolean containsKey;
        String str = this.j0;
        if (str == null && !this.i0) {
            this.i0 = true;
            Utilities.g.b(new p13(this, z));
            this.d0.setIcon(4, z, false);
        } else if (TextUtils.isEmpty(str)) {
            this.c0 = -1;
            this.d0.setIcon(4, z, false);
        } else {
            if (this.P != null) {
                containsKey = mk4.I(this.d).V(this.j0);
            } else {
                sz5 z3 = sz5.z();
                containsKey = z3.C.containsKey(this.j0);
            }
            if (!containsKey && this.k0) {
                gx3.q(this.d).v(this);
                byte b = this.T;
                if (b != 5 && b != 3) {
                    this.c0 = -1;
                } else {
                    boolean H = MediaController.x().H(this.V);
                    if (H && (!H || !MediaController.x().G())) {
                        this.c0 = 1;
                    } else {
                        this.c0 = 0;
                    }
                    this.d0.n(z2, 1.0f);
                }
            } else {
                gx3.q(this.d).a(this.j0, null, this);
                byte b2 = this.T;
                float f = 0.0f;
                if (b2 != 5 && b2 != 3) {
                    this.c0 = 1;
                    Float s = sz5.z().s(this.j0);
                    if (s != null) {
                        f = s.floatValue();
                    }
                    this.d0.n(false, f);
                } else if (!containsKey) {
                    this.c0 = 2;
                } else {
                    this.c0 = 4;
                    Float s2 = sz5.z().s(this.j0);
                    RadialProgress2 radialProgress2 = this.d0;
                    if (s2 != null) {
                        radialProgress2.n(z2, s2.floatValue());
                    } else {
                        radialProgress2.n(z2, 0.0f);
                    }
                }
            }
            this.d0.setIcon(getIconForCurrentState(), z, z2);
            invalidate();
        }
    }

    public TLRPC.BotInlineResult getBotInlineResult() {
        return this.N;
    }

    public int getDate() {
        return this.Q;
    }

    public TLRPC.Document getDocument() {
        return this.P;
    }

    public TLRPC.User getInlineBot() {
        return this.O;
    }

    public qh7 getMessageObject() {
        return this.V;
    }

    @Override
    public int getObserverTag() {
        return this.b0;
    }

    public Object getParentObject() {
        return this.e;
    }

    public ImageReceiver getPhotoImage() {
        return this.a;
    }

    public TLRPC.BotInlineResult getResult() {
        return this.N;
    }

    @Override
    public final void i(long j, long j2) {
        this.d0.n(true, Math.min(1.0f, ((float) j) / ((float) j2)));
        byte b = this.T;
        if (b != 3 && b != 5) {
            if (this.c0 != 1) {
                f(false, true);
            }
        } else if (this.c0 != 4) {
            f(false, true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        float f;
        super.onAttachedToWindow();
        if (this.a.H()) {
            f(false, false);
        }
        this.d0.d();
        if (this.h != null && getMeasuredWidth() > 0) {
            zmd zmdVar = this.h;
            int measuredWidth = getMeasuredWidth();
            if (this.U) {
                f = 4.0f;
            } else {
                f = 16.0f;
            }
            zmdVar.c(measuredWidth - cn.M(f));
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.J();
        this.d0.e();
        gx3.q(this.d).v(this);
        zmd zmdVar = this.h;
        if (zmdVar != null && zmdVar.r) {
            zmdVar.r = false;
            zmdVar.h.q(false);
            zmdVar.h.r();
            gnd.r(zmdVar.c);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b;
        TLRPC.BotInlineResult botInlineResult;
        int i;
        float f;
        float f2;
        zmd zmdVar = this.h;
        float f3 = 8.0f;
        float f4 = 2.0f;
        if (zmdVar != null) {
            if (this.U) {
                f3 = 2.0f;
            }
            float M = cn.M(f3);
            if (!this.U) {
                f4 = 6.0f;
            }
            zmdVar.a(canvas, M, cn.M(f4));
            if (this.n && !this.U) {
                canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, d7c.h0);
                return;
            }
            return;
        }
        ImageReceiver imageReceiver = this.a;
        dl2 dl2Var = this.f0;
        if (dl2Var != null && (dl2Var.a.q || !imageReceiver.A() || imageReceiver.l1 != 1.0f || PhotoViewer.Q0((qh7) this.e))) {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), this.a0);
        }
        if (this.K != null) {
            canvas.save();
            if (uo6.a0) {
                f2 = 8.0f;
            } else {
                f2 = cn.C;
            }
            canvas.translate(cn.M(f2), this.J);
            this.K.draw(canvas);
            canvas.restore();
        }
        StaticLayout staticLayout = this.M;
        z6c z6cVar = this.f;
        if (staticLayout != null) {
            d7c.a3.setColor(d7c.u0(d7c.t6, z6cVar));
            canvas.save();
            if (uo6.a0) {
                f = 8.0f;
            } else {
                f = cn.C;
            }
            canvas.translate(cn.M(f), this.L);
            this.M.draw(canvas);
            canvas.restore();
        }
        if (this.I != null) {
            d7c.a3.setColor(d7c.u0(d7c.D6, z6cVar));
            canvas.save();
            if (!uo6.a0) {
                f3 = cn.C;
            }
            canvas.translate(cn.M(f3), this.H);
            this.I.draw(canvas);
            canvas.restore();
        }
        boolean z = this.U;
        RadialProgress2 radialProgress2 = this.d0;
        if (!z) {
            boolean z2 = this.b;
            uf6 uf6Var = this.c;
            if (z2 && !PhotoViewer.S0(this.N)) {
                uf6Var.setAlpha((int) ((1.0f - imageReceiver.l1) * 255.0f));
            } else {
                uf6Var.setAlpha(255);
            }
            byte b2 = this.T;
            if (b2 != 3 && b2 != 5) {
                TLRPC.BotInlineResult botInlineResult2 = this.N;
                if (botInlineResult2 != null && botInlineResult2.type.equals("file")) {
                    int intrinsicWidth = d7c.g4.getIntrinsicWidth();
                    int intrinsicHeight = d7c.g4.getIntrinsicHeight();
                    int M2 = (int) (imageReceiver.O0 + ((cn.M(52.0f) - intrinsicWidth) / 2));
                    int M3 = (int) (imageReceiver.P0 + ((cn.M(52.0f) - intrinsicHeight) / 2));
                    float f5 = imageReceiver.O0;
                    canvas.drawRect(f5, imageReceiver.P0, cn.M(52.0f) + f5, imageReceiver.P0 + cn.M(52.0f), uf6.k);
                    d7c.g4.setBounds(M2, M3, intrinsicWidth + M2, intrinsicHeight + M3);
                    d7c.g4.draw(canvas);
                } else {
                    TLRPC.BotInlineResult botInlineResult3 = this.N;
                    if (botInlineResult3 != null && (botInlineResult3.type.equals("audio") || this.N.type.equals("voice"))) {
                        int intrinsicWidth2 = d7c.h4.getIntrinsicWidth();
                        int intrinsicHeight2 = d7c.h4.getIntrinsicHeight();
                        int M4 = (int) (imageReceiver.O0 + ((cn.M(52.0f) - intrinsicWidth2) / 2));
                        int M5 = (int) (imageReceiver.P0 + ((cn.M(52.0f) - intrinsicHeight2) / 2));
                        float f6 = imageReceiver.O0;
                        canvas.drawRect(f6, imageReceiver.P0, cn.M(52.0f) + f6, imageReceiver.P0 + cn.M(52.0f), uf6.k);
                        d7c.h4.setBounds(M4, M5, intrinsicWidth2 + M4, intrinsicHeight2 + M5);
                        d7c.h4.draw(canvas);
                    } else {
                        TLRPC.BotInlineResult botInlineResult4 = this.N;
                        if (botInlineResult4 != null && (botInlineResult4.type.equals("venue") || this.N.type.equals("geo"))) {
                            int intrinsicWidth3 = d7c.i4.getIntrinsicWidth();
                            int intrinsicHeight3 = d7c.i4.getIntrinsicHeight();
                            int M6 = (int) (imageReceiver.O0 + ((cn.M(52.0f) - intrinsicWidth3) / 2));
                            int M7 = (int) (imageReceiver.P0 + ((cn.M(52.0f) - intrinsicHeight3) / 2));
                            float f7 = imageReceiver.O0;
                            canvas.drawRect(f7, imageReceiver.P0, cn.M(52.0f) + f7, imageReceiver.P0 + cn.M(52.0f), uf6.k);
                            d7c.i4.setBounds(M6, M7, intrinsicWidth3 + M6, intrinsicHeight3 + M7);
                            d7c.i4.draw(canvas);
                        } else {
                            uf6Var.draw(canvas);
                        }
                    }
                }
            } else {
                if (this.r) {
                    i = d7c.Ud;
                } else {
                    i = d7c.Td;
                }
                radialProgress2.d = d7c.u0(i, z6cVar);
                radialProgress2.draw(canvas);
            }
        } else {
            TLRPC.BotInlineResult botInlineResult5 = this.N;
            if (botInlineResult5 != null) {
                TLRPC.BotInlineMessage botInlineMessage = botInlineResult5.send_message;
                if ((botInlineMessage instanceof TLRPC.TL_botInlineMessageMediaGeo) || (botInlineMessage instanceof TLRPC.TL_botInlineMessageMediaVenue)) {
                    int intrinsicWidth4 = d7c.i4.getIntrinsicWidth();
                    int intrinsicHeight4 = d7c.i4.getIntrinsicHeight();
                    float f8 = imageReceiver.O0;
                    float f9 = imageReceiver.Q0;
                    int x = (int) bs1.x(f9, intrinsicWidth4, 2.0f, f8);
                    float f10 = imageReceiver.P0;
                    float f11 = imageReceiver.R0;
                    int x2 = (int) bs1.x(f11, intrinsicHeight4, 2.0f, f10);
                    canvas.drawRect(f8, f10, f9 + f8, f10 + f11, uf6.k);
                    d7c.i4.setBounds(x, x2, intrinsicWidth4 + x, intrinsicHeight4 + x2);
                    d7c.i4.draw(canvas);
                }
            }
        }
        if (this.b) {
            if (this.N != null) {
                imageReceiver.u0(!PhotoViewer.S0(botInlineResult), false);
            }
            canvas.save();
            float f12 = this.l0;
            t71 t71Var = this.h0;
            if (t71Var != null) {
                f12 *= t71Var.a(0.1f);
            }
            canvas.scale(f12, f12, getMeasuredWidth() / 2, getMeasuredHeight() / 2);
            imageReceiver.g(canvas);
            canvas.restore();
        }
        if (this.U && ((b = this.T) == 7 || b == 2)) {
            radialProgress2.draw(canvas);
        }
        if (this.n && !this.U) {
            if (uo6.a0) {
                canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth() - cn.M(cn.C), getMeasuredHeight() - 1, d7c.h0);
            } else {
                canvas.drawLine(cn.M(cn.C), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, d7c.h0);
            }
        }
        if (this.s) {
            d7c.j4.setBounds(0, 0, getMeasuredWidth(), cn.M(3.0f));
            d7c.j4.draw(canvas);
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean z;
        boolean z2;
        String M0;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        StringBuilder sb = new StringBuilder();
        switch (this.T) {
            case 1:
                sb.append(uo6.M0(2131753928, null));
                break;
            case 2:
                sb.append(uo6.M0(2131753924, null));
                break;
            case 3:
                sb.append(uo6.M0(2131753935, null));
                break;
            case 4:
                sb.append(uo6.M0(2131753886, null));
                break;
            case 5:
                sb.append(uo6.M0(2131753905, null));
                break;
            case 6:
                sb.append(uo6.M0(2131753889, null));
                break;
            case 7:
                sb.append(uo6.M0(2131753901, null));
                break;
        }
        StaticLayout staticLayout = this.K;
        if (staticLayout != null && !TextUtils.isEmpty(staticLayout.getText())) {
            z = true;
        } else {
            z = false;
        }
        StaticLayout staticLayout2 = this.M;
        if (staticLayout2 != null && !TextUtils.isEmpty(staticLayout2.getText())) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.T == 5 && z && z2) {
            sb.append(", ");
            sb.append(uo6.a0("AccDescrMusicInfo", null, 2131754827, this.M.getText(), this.K.getText()));
        } else {
            if (z) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(this.K.getText());
            }
            if (z2) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(this.M.getText());
            }
        }
        accessibilityNodeInfo.setText(sb);
        dl2 dl2Var = this.f0;
        if (dl2Var != null && dl2Var.a.q) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(true);
        }
        byte b = this.T;
        if (b != 3 && b != 5) {
            return;
        }
        int iconForCurrentState = getIconForCurrentState();
        if (iconForCurrentState != 1) {
            if (iconForCurrentState != 2) {
                if (iconForCurrentState != 3) {
                    M0 = uo6.M0(2131754925, "AccActionPlay");
                } else {
                    M0 = uo6.M0(2131754937, "AccActionCancelDownload");
                }
            } else {
                M0 = uo6.M0(2131754934, "AccActionDownload");
            }
        } else {
            M0 = uo6.M0(2131754926, "AccActionPause");
        }
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, M0));
    }

    @Override
    public final void onMeasure(int r39, int r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r13.onMeasure(int, int):void");
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        TLRPC.WebDocument webDocument;
        if (!this.U && this.g0 != null && this.N != null) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            Typeface typeface = cn.a;
            byte b = this.T;
            uf6 uf6Var = this.c;
            boolean z = true;
            if (b != 3 && b != 5) {
                TLRPC.BotInlineResult botInlineResult = this.N;
                if (botInlineResult != null && (webDocument = botInlineResult.content) != null && !TextUtils.isEmpty(webDocument.url)) {
                    if (motionEvent.getAction() == 0) {
                        if (uf6Var.getBounds().contains(x, y)) {
                            this.r = true;
                        }
                    } else if (this.r) {
                        if (motionEvent.getAction() == 1) {
                            this.r = false;
                            playSoundEffect(0);
                            ((de7) this.g0).a.Z.b.k(getResult());
                        } else if (motionEvent.getAction() == 3) {
                            this.r = false;
                        } else if (motionEvent.getAction() == 2 && !uf6Var.getBounds().contains(x, y)) {
                            this.r = false;
                        }
                    }
                }
                z = false;
            } else {
                boolean contains = uf6Var.getBounds().contains(x, y);
                int action = motionEvent.getAction();
                RadialProgress2 radialProgress2 = this.d0;
                if (action == 0) {
                    if (contains) {
                        this.r = true;
                        radialProgress2.m(true, false);
                        invalidate();
                    }
                } else if (this.r) {
                    if (motionEvent.getAction() == 1) {
                        this.r = false;
                        playSoundEffect(0);
                        a();
                        invalidate();
                    } else if (motionEvent.getAction() == 3) {
                        this.r = false;
                        invalidate();
                    } else if (motionEvent.getAction() == 2 && !contains) {
                        this.r = false;
                        invalidate();
                    }
                    radialProgress2.m(this.r, false);
                }
                z = false;
            }
            if (!z) {
                return super.onTouchEvent(motionEvent);
            }
            return z;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        byte b;
        if (i == 16 && ((b = this.T) == 3 || b == 5)) {
            a();
            return true;
        }
        return super.performAccessibilityAction(i, bundle);
    }

    public void setCanPreviewGif(boolean z) {
        this.w = z;
    }

    public void setDelegate(q13 q13Var) {
        this.g0 = q13Var;
    }

    public void setIsKeyboard(boolean z) {
        this.x = z;
    }

    @Override
    public void setPressed(boolean z) {
        boolean z2;
        super.setPressed(z);
        t71 t71Var = this.h0;
        if (t71Var != null) {
            if (!z && !this.e0) {
                z2 = false;
            } else {
                z2 = true;
            }
            t71Var.c(z2);
        }
    }

    public void setScaled(boolean z) {
        boolean z2;
        this.e0 = z;
        t71 t71Var = this.h0;
        if (t71Var != null) {
            if (!isPressed() && !this.e0) {
                z2 = false;
            } else {
                z2 = true;
            }
            t71Var.c(z2);
        }
    }

    @Override
    public final void n(long j, long j2) {
    }

    public r13(Context context) {
        this(null, context, false);
    }
}
