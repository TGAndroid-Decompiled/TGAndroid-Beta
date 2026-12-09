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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public class gzb extends LinearLayout {
    public final psb E;
    public Drawable F;
    public boolean G;
    public final gn H;
    public ff0 a;
    public ff0 b;
    public Drawable c;
    public Drawable d;
    public ColorDrawable e;
    public boolean f;
    public boolean h;
    public final vd2[] n;
    public final Drawable r;
    public final jq5 s;
    public final int w;
    public e x;
    public int y;

    public gzb(Context context, jq5 jq5Var, int i, long j, iwb iwbVar) {
        super(context);
        String M0;
        String sb;
        int i2;
        String str;
        int i3;
        pa7 pa7Var;
        pa7 pa7Var2;
        boolean z;
        pa7 pa7Var3;
        boolean z2;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8 = i;
        this.n = new vd2[2];
        this.y = -1;
        this.E = new psb(this, (byte) 8);
        this.H = new gn(this, 0L, 350L, t63.h);
        this.w = i8;
        int i9 = njc.t0;
        this.s = jq5Var;
        setWillNotDraw(false);
        setOrientation(1);
        setPadding(0, bm.M(11.0f), 0, bm.M(11.0f));
        iwb iwbVar2 = iwbVar;
        this.r = nwb.W0(context, 2131231236, nwb.w0(nwb.b7, iwbVar2));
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
                i4 = 2131752400;
            } else {
                i4 = 2131743339;
            }
            tL_message.message = kh6.M0(i4, null);
            TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
            tL_message.reply_to = tL_messageReplyHeader;
            tL_messageReplyHeader.flags |= 1;
            if (i10 == 0) {
                tL_messageReplyHeader.reply_to_peer_id = new TLRPC.TL_peerUser();
                tL_message.reply_to.reply_to_peer_id.user_id = njc.h(njc.t0).e();
            } else {
                tL_messageReplyHeader.reply_to_peer_id = new TLRPC.TL_peerChannel();
                tL_message.reply_to.reply_to_peer_id.channel_id = -j;
            }
            TLRPC.Message message = new TLRPC.Message();
            tL_message.replyMessage = message;
            message.media = new TLRPC.TL_messageMediaEmpty();
            TLRPC.Message message2 = tL_message.replyMessage;
            if (i10 == 0) {
                message2.from_id = new TLRPC.TL_peerUser();
                tL_message.replyMessage.from_id.user_id = njc.h(njc.t0).e();
                tL_message.replyMessage.peer_id = new TLRPC.TL_peerUser();
                tL_message.replyMessage.peer_id.user_id = njc.h(njc.t0).e();
            } else {
                message2.from_id = new TLRPC.TL_peerChannel();
                TLRPC.Message message3 = tL_message.replyMessage;
                long j2 = -j;
                message3.from_id.channel_id = j2;
                message3.peer_id = new TLRPC.TL_peerChannel();
                tL_message.replyMessage.peer_id.channel_id = j2;
            }
            TLRPC.Message message4 = tL_message.replyMessage;
            if (z2) {
                i5 = 2131752397;
            } else {
                i5 = 2131743336;
            }
            message4.message = kh6.M0(i5, null);
            TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage = new TLRPC.TL_messageMediaWebPage();
            tL_message.media = tL_messageMediaWebPage;
            tL_messageMediaWebPage.webpage = new TLRPC.TL_webPage();
            TLRPC.WebPage webPage = tL_message.media.webpage;
            webPage.embed_url = "https://telegram.org/";
            webPage.flags |= 2;
            webPage.site_name = kh6.M0(2131689472, null);
            TLRPC.WebPage webPage2 = tL_message.media.webpage;
            webPage2.flags |= 4;
            if (z2) {
                i6 = 2131752398;
            } else {
                i6 = 2131743337;
            }
            webPage2.title = kh6.M0(i6, null);
            TLRPC.WebPage webPage3 = tL_message.media.webpage;
            webPage3.flags |= 8;
            if (z2) {
                i7 = 2131752399;
            } else {
                i7 = 2131743338;
            }
            webPage3.description = kh6.M0(i7, null);
            tL_message.date = currentTimeMillis - 3540;
            tL_message.dialog_id = 1L;
            tL_message.flags = 259;
            if (i10 == 0) {
                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                tL_message.from_id = tL_peerUser;
                tL_peerUser.user_id = njc.h(njc.t0).e();
            } else {
                TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                tL_message.from_id = tL_peerChannel;
                tL_peerChannel.channel_id = -j;
            }
            tL_message.id = 1;
            tL_message.out = false;
            if (i10 == 0) {
                TLRPC.TL_peerUser tL_peerUser2 = new TLRPC.TL_peerUser();
                tL_message.peer_id = tL_peerUser2;
                tL_peerUser2.user_id = 0L;
            } else {
                TLRPC.TL_peerChannel tL_peerChannel2 = new TLRPC.TL_peerChannel();
                tL_message.peer_id = tL_peerChannel2;
                tL_peerChannel2.channel_id = -j;
            }
            pa7 pa7Var4 = new pa7(njc.t0, tL_message, true, false);
            pa7Var4.w1 = true;
            pa7Var4.l2 = true;
            pa7Var4.S1 = false;
            pa7Var4.T = 1L;
            pa7Var = pa7Var4;
            pa7Var2 = null;
            i2 = 0;
            i3 = 4;
        } else if (i8 == 2) {
            TLRPC.TL_message tL_message2 = new TLRPC.TL_message();
            tL_message2.message = kh6.M0(2131751311, null);
            tL_message2.date = currentTimeMillis - 3540;
            tL_message2.dialog_id = 1L;
            tL_message2.flags = 259;
            TLRPC.TL_peerUser tL_peerUser3 = new TLRPC.TL_peerUser();
            tL_message2.from_id = tL_peerUser3;
            tL_peerUser3.user_id = njc.h(njc.t0).e();
            tL_message2.id = 1;
            tL_message2.media = new TLRPC.TL_messageMediaEmpty();
            tL_message2.out = false;
            TLRPC.TL_peerUser tL_peerUser4 = new TLRPC.TL_peerUser();
            tL_message2.peer_id = tL_peerUser4;
            tL_peerUser4.user_id = 0L;
            pa7Var = new pa7(njc.t0, tL_message2, true, false);
            pa7Var.S1 = false;
            pa7Var.T = 1L;
            pa7Var.G = kh6.M0(2131751309, null);
            pa7Var.m2 = context.getDrawable(2131231067);
            pa7Var.e1 = 5;
            pa7Var.f1 = 0L;
            i3 = 4;
            pa7Var2 = null;
            i2 = 0;
        } else {
            TLRPC.TL_message tL_message3 = new TLRPC.TL_message();
            if (i8 == 0) {
                M0 = kh6.M0(2131750558, null);
                tL_message3.message = M0;
            } else {
                M0 = kh6.M0(2131747989, null);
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
            TLRPC.TL_peerUser tL_peerUser5 = new TLRPC.TL_peerUser();
            tL_message3.from_id = tL_peerUser5;
            tL_peerUser5.user_id = njc.h(njc.t0).e();
            tL_message3.id = 1;
            tL_message3.media = new TLRPC.TL_messageMediaEmpty();
            tL_message3.out = true;
            TLRPC.TL_peerUser tL_peerUser6 = new TLRPC.TL_peerUser();
            tL_message3.peer_id = tL_peerUser6;
            tL_peerUser6.user_id = 0L;
            pa7 pa7Var5 = new pa7(njc.t0, tL_message3, true, false);
            TLRPC.TL_message tL_message4 = new TLRPC.TL_message();
            if (i8 == 0) {
                sb = kh6.M0(2131750560, null);
                tL_message4.message = sb;
            } else {
                String M02 = kh6.M0(2131747991, null);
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
            TLRPC.TL_peerUser tL_peerUser7 = new TLRPC.TL_peerUser();
            tL_message4.from_id = tL_peerUser7;
            tL_peerUser7.user_id = njc.h(njc.t0).e();
            tL_message4.id = 1;
            tL_message4.media = new TLRPC.TL_messageMediaEmpty();
            tL_message4.out = true;
            TLRPC.TL_peerUser tL_peerUser8 = new TLRPC.TL_peerUser();
            tL_message4.peer_id = tL_peerUser8;
            tL_peerUser8.user_id = 0L;
            pa7 pa7Var6 = new pa7(njc.t0, tL_message4, true, false);
            pa7Var6.S1 = false;
            pa7Var6.e1 = 5;
            pa7Var6.f1 = 0L;
            pa7Var6.T = 1L;
            TLRPC.TL_message tL_message5 = new TLRPC.TL_message();
            if (i8 == 0) {
                tL_message5.message = kh6.M0(2131750561, null);
            } else {
                tL_message5.message = kh6.M0(2131747992, null);
            }
            tL_message5.date = i11;
            tL_message5.dialog_id = 1L;
            tL_message5.flags = 265;
            tL_message5.from_id = new TLRPC.TL_peerUser();
            tL_message5.id = 1;
            TLRPC.TL_messageReplyHeader tL_messageReplyHeader2 = new TLRPC.TL_messageReplyHeader();
            tL_message5.reply_to = tL_messageReplyHeader2;
            tL_messageReplyHeader2.flags |= 16;
            tL_messageReplyHeader2.reply_to_msg_id = 5;
            tL_message5.media = new TLRPC.TL_messageMediaEmpty();
            i2 = 0;
            tL_message5.out = false;
            TLRPC.TL_peerUser tL_peerUser9 = new TLRPC.TL_peerUser();
            tL_message5.peer_id = tL_peerUser9;
            tL_peerUser9.user_id = njc.h(njc.t0).e();
            pa7 pa7Var7 = new pa7(njc.t0, tL_message5, true, false);
            if (i8 == 0) {
                str = null;
            } else {
                str = null;
                pa7Var7.D0 = kh6.M0(2131747990, null);
            }
            pa7Var7.T = 1L;
            pa7Var7.S1 = false;
            pa7Var7.C = pa7Var5;
            i3 = 4;
            if (i8 == 4) {
                TLRPC.TL_user tL_user = new TLRPC.TL_user();
                String M03 = kh6.M0(2131749133, str);
                tL_user.first_name = M03;
                pa7Var7.G = M03;
                pa7Var7.m2 = new zc0(0, tL_user);
            }
            pa7Var = pa7Var6;
            pa7Var2 = pa7Var7;
        }
        int i12 = i2;
        while (true) {
            vd2[] vd2VarArr = this.n;
            if (i12 < vd2VarArr.length) {
                int i13 = i3;
                int i14 = i8;
                vd2VarArr[i12] = new fzb(this, context, i9, iwbVar2, context, i14);
                this.n[i12].setDelegate(new n19(this, (byte) 19));
                vd2 vd2Var = this.n[i12];
                if (i14 != 2 && i14 != i13) {
                    z = i2;
                } else {
                    z = 1;
                }
                vd2Var.h6 = z;
                vd2Var.setFullyDraw(true);
                if (i12 == 0) {
                    pa7Var3 = pa7Var2;
                } else {
                    pa7Var3 = pa7Var;
                }
                if (pa7Var3 != null) {
                    this.n[i12].w3(pa7Var3, null, false, false, false, false);
                    addView(this.n[i12], k1f.o(-1, -2));
                }
                i12++;
                iwbVar2 = iwbVar;
                i3 = i13;
                i8 = i14;
            } else {
                return;
            }
        }
    }

    private Drawable getCompactBackground() {
        int x0 = nwb.x0(null, nwb.ua, false);
        ColorDrawable colorDrawable = this.e;
        if (colorDrawable == null || colorDrawable.getColor() != x0) {
            this.e = new ColorDrawable(x0);
        }
        return this.e;
    }

    public final boolean a() {
        int i = this.w;
        if (i != 3 && i != 0) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.w != 2 && !a()) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public vd2[] getCells() {
        return this.n;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        int i = 0;
        while (true) {
            vd2[] vd2VarArr = this.n;
            if (i < vd2VarArr.length) {
                vd2VarArr[i].invalidate();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable drawable = this.F;
        if (drawable instanceof da2) {
            ((da2) drawable).f(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ff0 ff0Var = this.a;
        if (ff0Var != null) {
            ff0Var.dispose();
            this.a = null;
        }
        ff0 ff0Var2 = this.b;
        if (ff0Var2 != null) {
            ff0Var2.dispose();
            this.b = null;
        }
        Drawable drawable = this.F;
        if (drawable instanceof da2) {
            ((da2) drawable).g(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        boolean z;
        float e;
        Drawable drawable;
        int i;
        boolean z2;
        Drawable drawable2 = this.F;
        if (drawable2 == null) {
            drawable2 = nwb.s0();
        }
        if (nwb.d != null) {
            invalidate();
        }
        if (this.F == null && bna.C0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            drawable2 = getCompactBackground();
        }
        if (this.f != z) {
            this.f = z;
            if (this.c != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.h = z2;
        }
        Drawable drawable3 = this.c;
        gn gnVar = this.H;
        if (drawable2 != drawable3 && drawable2 != null) {
            if (!nwb.h1() && !this.G && !this.h) {
                ff0 ff0Var = this.a;
                if (ff0Var != null) {
                    ff0Var.dispose();
                    this.a = null;
                }
            } else {
                this.d = this.c;
                this.b = this.a;
            }
            this.c = drawable2;
            gnVar.e(true, 0.0f);
        }
        boolean z3 = this.G;
        jq5 jq5Var = this.s;
        if (!z3 && !this.h) {
            e = jq5Var.getThemeAnimationValue();
        } else {
            e = gnVar.e(false, 1.0f);
        }
        for (int i2 = 0; i2 < 2; i2++) {
            if (i2 == 0) {
                drawable = this.d;
            } else {
                drawable = this.c;
            }
            if (drawable != null) {
                if (i2 == 1 && this.d != null && (jq5Var != null || this.G)) {
                    i = (int) (255.0f * e);
                } else {
                    i = 255;
                }
                if (i > 0) {
                    drawable.setAlpha(i);
                    if (!(drawable instanceof ColorDrawable) && !(drawable instanceof GradientDrawable) && !(drawable instanceof kn7)) {
                        if (drawable instanceof BitmapDrawable) {
                            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
                            bitmapDrawable.setFilterBitmap(true);
                            if (bitmapDrawable.getTileModeX() == Shader.TileMode.REPEAT) {
                                canvas.save();
                                float f = 2.0f / bm.p;
                                canvas.scale(f, f);
                                drawable.setBounds(0, 0, (int) Math.ceil(getMeasuredWidth() / f), (int) Math.ceil(getMeasuredHeight() / f));
                            } else {
                                int measuredHeight = getMeasuredHeight();
                                float max = Math.max(getMeasuredWidth() / drawable.getIntrinsicWidth(), measuredHeight / drawable.getIntrinsicHeight());
                                int ceil = (int) Math.ceil(drawable.getIntrinsicWidth() * max);
                                int ceil2 = (int) Math.ceil(drawable.getIntrinsicHeight() * max);
                                int measuredWidth = (getMeasuredWidth() - ceil) / 2;
                                int i3 = (measuredHeight - ceil2) / 2;
                                canvas.save();
                                canvas.clipRect(0, 0, ceil, getMeasuredHeight());
                                drawable.setBounds(measuredWidth, i3, ceil + measuredWidth, ceil2 + i3);
                            }
                            drawable.draw(canvas);
                            canvas.restore();
                        } else {
                            pgb.j(canvas, drawable, getWidth(), getHeight());
                        }
                    } else {
                        drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                        if (drawable instanceof gf0) {
                            this.a = ((gf0) drawable).b(canvas, this);
                        } else {
                            drawable.draw(canvas);
                        }
                    }
                    if (i2 == 0 && this.d != null && e >= 1.0f) {
                        ff0 ff0Var2 = this.b;
                        if (ff0Var2 != null) {
                            ff0Var2.dispose();
                            this.b = null;
                        }
                        this.d = null;
                        this.h = false;
                        invalidate();
                    }
                }
            }
        }
        if ((getParent() instanceof hf9) && ((hf9) getParent()).g1()) {
            return;
        }
        int measuredWidth2 = getMeasuredWidth();
        int measuredHeight2 = getMeasuredHeight();
        Drawable drawable4 = this.r;
        drawable4.setBounds(0, 0, measuredWidth2, measuredHeight2);
        drawable4.draw(canvas);
    }

    @Override
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.w != 2 && !a()) {
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.w != 2 && !a()) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setOverrideBackground(Drawable drawable) {
        this.F = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        if ((this.F instanceof da2) && isAttachedToWindow()) {
            ((da2) this.F).f(this);
        }
        invalidate();
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.F && drawable != this.d && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }

    @Override
    public final void dispatchSetPressed(boolean z) {
    }

    public gzb(Context context, jq5 jq5Var, int i) {
        this(context, jq5Var, i, 0L, null);
    }
}
