package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public class ule extends LinearLayout {
    public int H;
    public final ghb I;
    public tle J;
    public Drawable K;
    public boolean L;
    public final sn M;
    public vf0 a;
    public vf0 b;
    public Drawable c;
    public Drawable d;
    public ColorDrawable e;
    public boolean f;
    public boolean h;
    public boolean n;
    public final od2[] r;
    public final Drawable s;
    public final jr5 w;
    public final int x;
    public e y;

    public ule(Context context, jr5 jr5Var, int i, long j, wie wieVar) {
        super(context);
        Context context2;
        String M0;
        String sb;
        String str;
        int i2;
        int i3;
        xa7 xa7Var;
        xa7 xa7Var2;
        boolean z;
        xa7 xa7Var3;
        boolean z2;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8 = i;
        this.r = new od2[2];
        this.H = -1;
        this.I = new ghb(this, (byte) 21);
        this.M = new sn(this, 0L, 350L, h63.h);
        this.x = i8;
        int i9 = b6f.w0;
        this.w = jr5Var;
        setWillNotDraw(false);
        setOrientation(1);
        setPadding(0, nm.M(11.0f), 0, nm.M(11.0f));
        wie wieVar2 = wieVar;
        this.s = aje.X0(context, 2131231239, aje.u0(aje.V6, wieVar2));
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        if (i8 == 3) {
            int i10 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            if (i10 < 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            if (z2) {
                i4 = 2131752366;
            } else {
                i4 = 2131743200;
            }
            tL_message.message = ki6.M0(i4, null);
            TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
            tL_message.reply_to = tL_messageReplyHeader;
            tL_messageReplyHeader.flags |= 1;
            if (i10 == 0) {
                tL_messageReplyHeader.reply_to_peer_id = new TLObject();
                tL_message.reply_to.reply_to_peer_id.user_id = b6f.h(b6f.w0).e();
            } else {
                tL_messageReplyHeader.reply_to_peer_id = new TLObject();
                tL_message.reply_to.reply_to_peer_id.channel_id = -j;
            }
            TLRPC.Message message = new TLRPC.Message();
            tL_message.replyMessage = message;
            message.media = new TLRPC.TL_messageMediaEmpty();
            TLRPC.Message message2 = tL_message.replyMessage;
            if (i10 == 0) {
                message2.from_id = new TLObject();
                tL_message.replyMessage.from_id.user_id = b6f.h(b6f.w0).e();
                tL_message.replyMessage.peer_id = new TLObject();
                tL_message.replyMessage.peer_id.user_id = b6f.h(b6f.w0).e();
            } else {
                message2.from_id = new TLObject();
                TLRPC.Message message3 = tL_message.replyMessage;
                long j2 = -j;
                message3.from_id.channel_id = j2;
                message3.peer_id = new TLObject();
                tL_message.replyMessage.peer_id.channel_id = j2;
            }
            TLRPC.Message message4 = tL_message.replyMessage;
            if (z2) {
                i5 = 2131752363;
            } else {
                i5 = 2131743197;
            }
            message4.message = ki6.M0(i5, null);
            TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage = new TLRPC.TL_messageMediaWebPage();
            tL_message.media = tL_messageMediaWebPage;
            tL_messageMediaWebPage.webpage = new j2d();
            j2d j2dVar = tL_message.media.webpage;
            j2dVar.embed_url = "https://telegram.org/";
            j2dVar.flags |= 2;
            j2dVar.site_name = ki6.M0(2131689472, null);
            j2d j2dVar2 = tL_message.media.webpage;
            j2dVar2.flags |= 4;
            if (z2) {
                i6 = 2131752364;
            } else {
                i6 = 2131743198;
            }
            j2dVar2.title = ki6.M0(i6, null);
            j2d j2dVar3 = tL_message.media.webpage;
            j2dVar3.flags |= 8;
            if (z2) {
                i7 = 2131752365;
            } else {
                i7 = 2131743199;
            }
            j2dVar3.description = ki6.M0(i7, null);
            tL_message.date = currentTimeMillis - 3540;
            tL_message.dialog_id = 1L;
            tL_message.flags = 259;
            if (i10 == 0) {
                ?? tLObject = new TLObject();
                tL_message.from_id = tLObject;
                tLObject.user_id = b6f.h(b6f.w0).e();
            } else {
                ?? tLObject2 = new TLObject();
                tL_message.from_id = tLObject2;
                tLObject2.channel_id = -j;
            }
            tL_message.id = 1;
            tL_message.out = false;
            if (i10 == 0) {
                ?? tLObject3 = new TLObject();
                tL_message.peer_id = tLObject3;
                tLObject3.user_id = 0L;
            } else {
                ?? tLObject4 = new TLObject();
                tL_message.peer_id = tLObject4;
                tLObject4.channel_id = -j;
            }
            xa7 xa7Var4 = new xa7(b6f.w0, tL_message, true, false);
            xa7Var4.w1 = true;
            xa7Var4.m2 = true;
            xa7Var4.S1 = false;
            xa7Var4.T = 1L;
            context2 = context;
            xa7Var2 = xa7Var4;
            xa7Var = null;
            i3 = 0;
            i2 = 4;
        } else if (i8 == 2) {
            TLRPC.TL_message tL_message2 = new TLRPC.TL_message();
            tL_message2.message = ki6.M0(2131751276, null);
            tL_message2.date = currentTimeMillis - 3540;
            tL_message2.dialog_id = 1L;
            tL_message2.flags = 259;
            ?? tLObject5 = new TLObject();
            tL_message2.from_id = tLObject5;
            tLObject5.user_id = b6f.h(b6f.w0).e();
            tL_message2.id = 1;
            tL_message2.media = new TLRPC.TL_messageMediaEmpty();
            tL_message2.out = false;
            ?? tLObject6 = new TLObject();
            tL_message2.peer_id = tLObject6;
            tLObject6.user_id = 0L;
            xa7Var2 = new xa7(b6f.w0, tL_message2, true, false);
            xa7Var2.S1 = false;
            xa7Var2.T = 1L;
            xa7Var2.G = ki6.M0(2131751274, null);
            context2 = context;
            xa7Var2.n2 = context2.getDrawable(2131231068);
            xa7Var2.e1 = 5;
            xa7Var2.f1 = 0L;
            i2 = 4;
            xa7Var = null;
            i3 = 0;
        } else {
            context2 = context;
            TLRPC.TL_message tL_message3 = new TLRPC.TL_message();
            if (i8 == 0) {
                M0 = ki6.M0(2131750523, null);
                tL_message3.message = M0;
            } else {
                M0 = ki6.M0(2131747888, null);
                tL_message3.message = M0;
            }
            int indexOf = M0.indexOf("👋");
            if (indexOf >= 0) {
                TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = new TLRPC.TL_messageEntityCustomEmoji();
                tL_messageEntityCustomEmoji.offset = indexOf;
                tL_messageEntityCustomEmoji.length = 2;
                tL_messageEntityCustomEmoji.document_id = 5386654653003864312L;
                tL_message3.entities.add(tL_messageEntityCustomEmoji);
            }
            int i11 = currentTimeMillis - 3540;
            tL_message3.date = i11;
            tL_message3.dialog_id = 1L;
            tL_message3.flags = 259;
            ?? tLObject7 = new TLObject();
            tL_message3.from_id = tLObject7;
            tLObject7.user_id = b6f.h(b6f.w0).e();
            tL_message3.id = 1;
            tL_message3.media = new TLRPC.TL_messageMediaEmpty();
            tL_message3.out = true;
            ?? tLObject8 = new TLObject();
            tL_message3.peer_id = tLObject8;
            tLObject8.user_id = 0L;
            xa7 xa7Var5 = new xa7(b6f.w0, tL_message3, true, false);
            TLRPC.TL_message tL_message4 = new TLRPC.TL_message();
            if (i8 == 0) {
                sb = ki6.M0(2131750525, null);
                tL_message4.message = sb;
            } else {
                String M02 = ki6.M0(2131747890, null);
                StringBuilder sb2 = new StringBuilder(M02);
                int indexOf2 = M02.indexOf(42);
                int lastIndexOf = M02.lastIndexOf(42);
                if (indexOf2 != -1 && lastIndexOf != -1) {
                    sb2.replace(lastIndexOf, lastIndexOf + 1, "");
                    sb2.replace(indexOf2, indexOf2 + 1, "");
                    TLRPC.TL_messageEntityTextUrl tL_messageEntityTextUrl = new TLRPC.TL_messageEntityTextUrl();
                    tL_messageEntityTextUrl.offset = indexOf2;
                    tL_messageEntityTextUrl.length = (lastIndexOf - indexOf2) - 1;
                    tL_messageEntityTextUrl.url = "https://telegram.org";
                    tL_message4.entities.add(tL_messageEntityTextUrl);
                }
                sb = sb2.toString();
                tL_message4.message = sb;
            }
            int indexOf3 = sb.indexOf("😎");
            if (indexOf3 >= 0) {
                TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji2 = new TLRPC.TL_messageEntityCustomEmoji();
                tL_messageEntityCustomEmoji2.offset = indexOf3;
                tL_messageEntityCustomEmoji2.length = 2;
                tL_messageEntityCustomEmoji2.document_id = 5373141891321699086L;
                tL_message4.entities.add(tL_messageEntityCustomEmoji2);
            }
            tL_message4.date = currentTimeMillis - 2640;
            tL_message4.dialog_id = 1L;
            tL_message4.flags = 259;
            ?? tLObject9 = new TLObject();
            tL_message4.from_id = tLObject9;
            tLObject9.user_id = b6f.h(b6f.w0).e();
            tL_message4.id = 1;
            tL_message4.media = new TLRPC.TL_messageMediaEmpty();
            tL_message4.out = true;
            ?? tLObject10 = new TLObject();
            tL_message4.peer_id = tLObject10;
            tLObject10.user_id = 0L;
            xa7 xa7Var6 = new xa7(b6f.w0, tL_message4, true, false);
            xa7Var6.S1 = false;
            xa7Var6.e1 = 5;
            xa7Var6.f1 = 0L;
            xa7Var6.T = 1L;
            TLRPC.TL_message tL_message5 = new TLRPC.TL_message();
            if (i8 == 0) {
                tL_message5.message = ki6.M0(2131750526, null);
            } else {
                tL_message5.message = ki6.M0(2131747891, null);
            }
            tL_message5.date = i11;
            tL_message5.dialog_id = 1L;
            tL_message5.flags = 265;
            tL_message5.from_id = new TLObject();
            tL_message5.id = 1;
            TLRPC.TL_messageReplyHeader tL_messageReplyHeader2 = new TLRPC.TL_messageReplyHeader();
            tL_message5.reply_to = tL_messageReplyHeader2;
            tL_messageReplyHeader2.flags |= 16;
            tL_messageReplyHeader2.reply_to_msg_id = 5;
            tL_message5.media = new TLRPC.TL_messageMediaEmpty();
            tL_message5.out = false;
            ?? tLObject11 = new TLObject();
            tL_message5.peer_id = tLObject11;
            tLObject11.user_id = b6f.h(b6f.w0).e();
            xa7 xa7Var7 = new xa7(b6f.w0, tL_message5, true, false);
            if (i8 == 0) {
                str = null;
            } else {
                str = null;
                xa7Var7.D0 = ki6.M0(2131747889, null);
            }
            xa7Var7.T = 1L;
            xa7Var7.S1 = false;
            xa7Var7.C = xa7Var5;
            if (i8 == 0) {
                xa7Var7.G = ki6.M0(2131752133, str);
                xa7Var7.n2 = context2.getDrawable(2131232897);
            }
            i2 = 4;
            if (i8 == 4) {
                qzc qzcVar = new qzc();
                String M03 = ki6.M0(2131749037, str);
                qzcVar.first_name = M03;
                xa7Var7.G = M03;
                i3 = 0;
                xa7Var7.n2 = new sd0(0, qzcVar);
            } else {
                i3 = 0;
            }
            xa7Var = xa7Var7;
            xa7Var2 = xa7Var6;
        }
        int i12 = i3;
        while (true) {
            od2[] od2VarArr = this.r;
            if (i12 < od2VarArr.length) {
                int i13 = i2;
                int i14 = i8;
                od2VarArr[i12] = new rle(this, context2, i9, wieVar2, context, i14);
                this.r[i12].setDelegate(new x6b(this, (byte) 5));
                od2 od2Var = this.r[i12];
                if (i14 != 2 && i14 != i13) {
                    z = i3;
                } else {
                    z = 1;
                }
                od2Var.l6 = z;
                od2Var.setFullyDraw(true);
                if (i14 == 0) {
                    this.r[i12].Q6 = new nd2();
                }
                if (i12 == 0) {
                    xa7Var3 = xa7Var;
                } else {
                    xa7Var3 = xa7Var2;
                }
                if (xa7Var3 != null) {
                    this.r[i12].M3(xa7Var3, null, false, false, false);
                    addView(this.r[i12], nqh.o(-1, -2));
                }
                i12++;
                context2 = context;
                wieVar2 = wieVar;
                i2 = i13;
                i8 = i14;
            } else {
                return;
            }
        }
    }

    private Drawable getCompactBackground() {
        int v0 = aje.v0(null, aje.oa, false);
        ColorDrawable colorDrawable = this.e;
        if (colorDrawable == null || colorDrawable.getColor() != v0) {
            this.e = new ColorDrawable(v0);
        }
        return this.e;
    }

    public final boolean a() {
        int i = this.x;
        if (i != 3 && i != 0) {
            return false;
        }
        return true;
    }

    public final void b(Canvas canvas, Drawable drawable, int i) {
        drawable.setAlpha(i);
        if (!(drawable instanceof ColorDrawable) && !(drawable instanceof GradientDrawable) && !(drawable instanceof wn7)) {
            if (drawable instanceof BitmapDrawable) {
                BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
                bitmapDrawable.setFilterBitmap(true);
                if (bitmapDrawable.getTileModeX() == Shader.TileMode.REPEAT) {
                    canvas.save();
                    float f = 2.0f / nm.p;
                    canvas.scale(f, f);
                    drawable.setBounds(0, 0, (int) Math.ceil(getMeasuredWidth() / f), (int) Math.ceil(getMeasuredHeight() / f));
                } else {
                    int measuredHeight = getMeasuredHeight();
                    float max = Math.max(getMeasuredWidth() / drawable.getIntrinsicWidth(), measuredHeight / drawable.getIntrinsicHeight());
                    int ceil = (int) Math.ceil(drawable.getIntrinsicWidth() * max);
                    int ceil2 = (int) Math.ceil(drawable.getIntrinsicHeight() * max);
                    int measuredWidth = (getMeasuredWidth() - ceil) / 2;
                    int i2 = (measuredHeight - ceil2) / 2;
                    canvas.save();
                    canvas.clipRect(0, 0, ceil, getMeasuredHeight());
                    drawable.setBounds(measuredWidth, i2, ceil + measuredWidth, ceil2 + i2);
                }
                drawable.draw(canvas);
                canvas.restore();
                return;
            }
            kgb.j(canvas, drawable, getWidth(), getHeight());
            return;
        }
        drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
        if (drawable instanceof wf0) {
            this.a = ((wf0) drawable).b(canvas, this);
        } else {
            drawable.draw(canvas);
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ule.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.x != 2 && !a()) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public od2[] getCells() {
        return this.r;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        int i = 0;
        while (true) {
            od2[] od2VarArr = this.r;
            if (i < od2VarArr.length) {
                od2VarArr[i].invalidate();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable drawable = this.K;
        if (drawable instanceof v92) {
            ((v92) drawable).f(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        vf0 vf0Var = this.a;
        if (vf0Var != null) {
            vf0Var.dispose();
            this.a = null;
        }
        vf0 vf0Var2 = this.b;
        if (vf0Var2 != null) {
            vf0Var2.dispose();
            this.b = null;
        }
        Drawable drawable = this.K;
        if (drawable instanceof v92) {
            ((v92) drawable).g(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        boolean z;
        boolean z2;
        float f;
        Drawable drawable;
        int i;
        boolean z3;
        Drawable drawable2 = this.K;
        if (drawable2 == null) {
            drawable2 = aje.r0();
        }
        if (aje.d != null) {
            invalidate();
        }
        if (this.K == null && fna.B0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            drawable2 = getCompactBackground();
        }
        if (this.f != z) {
            this.f = z;
            if (this.c != null && !this.n) {
                z3 = true;
            } else {
                z3 = false;
            }
            this.h = z3;
            this.n = false;
        }
        Drawable drawable3 = this.c;
        sn snVar = this.M;
        if (drawable2 != drawable3 && drawable2 != null) {
            if (!aje.g1() && !this.L && !this.h) {
                vf0 vf0Var = this.a;
                if (vf0Var != null) {
                    vf0Var.dispose();
                    this.a = null;
                }
            } else {
                this.d = this.c;
                this.b = this.a;
            }
            this.c = drawable2;
            snVar.f(true, 0.0f);
        }
        if (this.J != null && this.c != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            b(canvas, this.c, 255);
            Drawable drawable4 = this.d;
            if (drawable4 != null) {
                this.J.e(canvas, drawable4);
            }
        }
        boolean z4 = this.L;
        jr5 jr5Var = this.w;
        if (!z4 && !this.h) {
            f = jr5Var.getThemeAnimationValue();
        } else {
            f = snVar.f(false, 1.0f);
        }
        for (int i2 = 0; i2 < 2 && !z2; i2++) {
            if (i2 == 0) {
                drawable = this.d;
            } else {
                drawable = this.c;
            }
            if (drawable != null) {
                if (i2 == 1 && this.d != null && (jr5Var != null || this.L)) {
                    i = (int) (255.0f * f);
                } else {
                    i = 255;
                }
                if (i > 0) {
                    b(canvas, drawable, i);
                    if (i2 == 0 && this.d != null && f >= 1.0f) {
                        vf0 vf0Var2 = this.b;
                        if (vf0Var2 != null) {
                            vf0Var2.dispose();
                            this.b = null;
                        }
                        this.d = null;
                        this.h = false;
                        invalidate();
                    }
                }
            }
        }
        if ((getParent() instanceof kf9) && ((kf9) getParent()).h1()) {
            return;
        }
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        Drawable drawable5 = this.s;
        drawable5.setBounds(0, 0, measuredWidth, measuredHeight);
        drawable5.draw(canvas);
    }

    @Override
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.x != 2 && !a()) {
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.x != 2 && !a()) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setOverrideBackground(Drawable drawable) {
        this.K = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        if ((this.K instanceof v92) && isAttachedToWindow()) {
            ((v92) this.K).f(this);
        }
        invalidate();
    }

    public void setStyleMorphProgress(float f) {
        tle tleVar = this.J;
        if (tleVar != null) {
            tleVar.b = f;
            invalidate();
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.K && drawable != this.d && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }

    @Override
    public final void dispatchSetPressed(boolean z) {
    }

    public ule(Context context, jr5 jr5Var, int i) {
        this(context, jr5Var, i, 0L, null);
    }
}
