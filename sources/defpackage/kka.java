package defpackage;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class kka extends FrameLayout {
    public boolean a;
    public TextView b;
    public TextView c;
    public TextView d;
    public TextView e;
    public mf0 f;
    public mf0 h;
    public ad0 n;
    public boolean r;
    public gn s;
    public LinearLayout w;
    public int x;

    public static jp2 a(int i, String str) {
        TLRPC.TL_authorization tL_authorization = new TLRPC.TL_authorization();
        tL_authorization.device_model = str;
        tL_authorization.platform = str;
        tL_authorization.app_name = str;
        return b(i, tL_authorization);
    }

    public static jp2 b(int i, TLRPC.TL_authorization tL_authorization) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int v0;
        String lowerCase = tL_authorization.platform.toLowerCase();
        if (lowerCase.isEmpty()) {
            lowerCase = tL_authorization.system_version.toLowerCase();
        }
        String lowerCase2 = tL_authorization.device_model.toLowerCase();
        if (lowerCase2.contains("safari")) {
            i2 = p0c.O7;
            i3 = p0c.V7;
            i4 = 2131231050;
        } else if (lowerCase2.contains("edge")) {
            i2 = p0c.O7;
            i3 = p0c.V7;
            i4 = 2131231046;
        } else if (lowerCase2.contains("chrome")) {
            i2 = p0c.O7;
            i3 = p0c.V7;
            i4 = 2131231045;
        } else if (lowerCase2.contains("opera")) {
            i2 = p0c.O7;
            i3 = p0c.V7;
            i4 = 2131231048;
        } else if (lowerCase2.contains("firefox")) {
            i2 = p0c.O7;
            i3 = p0c.V7;
            i4 = 2131231047;
        } else {
            if (lowerCase2.contains("vivaldi")) {
                i2 = p0c.O7;
                i3 = p0c.V7;
            } else if (lowerCase.contains("ios")) {
                if (lowerCase2.contains("ipad")) {
                    i6 = 2131231044;
                } else {
                    i6 = 2131231042;
                }
                i4 = i6;
                i2 = p0c.N7;
                i3 = p0c.U7;
            } else if (lowerCase.contains("windows")) {
                i2 = p0c.M7;
                i3 = p0c.T7;
                i4 = 2131231040;
            } else if (lowerCase.contains("macos")) {
                i2 = p0c.M7;
                i3 = p0c.T7;
                i4 = 2131231038;
            } else if (lowerCase.contains("android")) {
                if (lowerCase2.contains("tab")) {
                    i5 = 2131231043;
                } else {
                    i5 = 2131231041;
                }
                i4 = i5;
                i2 = p0c.L7;
                i3 = p0c.S7;
            } else {
                if (lowerCase.contains("fragment")) {
                    i4 = 2131231217;
                } else if (lowerCase.equalsIgnoreCase("search")) {
                    i2 = p0c.N7;
                    i3 = p0c.U7;
                    i4 = 2131232368;
                } else if (lowerCase.contains("anonymous")) {
                    i2 = p0c.N7;
                    i3 = p0c.U7;
                    i4 = 2131231617;
                } else if (lowerCase.contains("premiumbot")) {
                    i2 = p0c.hk;
                    i3 = p0c.gk;
                    i4 = 2131231177;
                } else if (lowerCase.contains("ads")) {
                    i2 = p0c.O7;
                    i3 = p0c.V7;
                    i4 = 2131232102;
                } else if (lowerCase.contains("api")) {
                    i2 = p0c.L7;
                    i3 = p0c.S7;
                    i4 = 2131231139;
                } else if (lowerCase.equals("?")) {
                    i4 = 2131232138;
                } else if (tL_authorization.app_name.toLowerCase().contains("desktop")) {
                    i2 = p0c.M7;
                    i3 = p0c.T7;
                    i4 = 2131231039;
                } else {
                    i2 = p0c.O7;
                    i3 = p0c.V7;
                }
                i2 = -1;
                i3 = -1;
            }
            i4 = 2131231049;
        }
        Drawable mutate = a.b.getDrawable(i4).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(p0c.v0(null, p0c.D7, false), PorterDuff.Mode.SRC_IN));
        float f = i;
        int M = bm.M(f);
        int i7 = -16777216;
        if (i2 == -1) {
            v0 = -16777216;
        } else {
            v0 = p0c.v0(null, i2, false);
        }
        if (i3 != -1) {
            i7 = p0c.v0(null, i3, false);
        }
        ba baVar = new ba((byte) 3);
        baVar.b = M;
        Paint paint = new Paint(1);
        baVar.c = paint;
        paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, M, new int[]{v0, i7}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
        jp2 jp2Var = new jp2(baVar, mutate);
        if (lowerCase != null && lowerCase.contains("fragment")) {
            jp2Var.e = (int) ((mutate.getIntrinsicWidth() / 44.0f) * f);
            jp2Var.f = (int) ((mutate.getIntrinsicHeight() / 44.0f) * f);
        }
        return jp2Var;
    }

    private void setContentAlpha(float f) {
        TextView textView = this.e;
        if (textView != null) {
            textView.setAlpha(f);
        }
        TextView textView2 = this.d;
        if (textView2 != null) {
            textView2.setAlpha(f);
        }
        TextView textView3 = this.b;
        if (textView3 != null) {
            textView3.setAlpha(f);
        }
        TextView textView4 = this.c;
        if (textView4 != null) {
            textView4.setAlpha(f);
        }
        mf0 mf0Var = this.h;
        if (mf0Var != null) {
            mf0Var.setAlpha(f);
        }
        mf0 mf0Var2 = this.f;
        if (mf0Var2 != null) {
            mf0Var2.setAlpha(1.0f - f);
        }
        LinearLayout linearLayout = this.w;
        if (linearLayout != null) {
            linearLayout.setAlpha(f);
        }
    }

    public final void c(TLObject tLObject, boolean z) {
        String str;
        String e1;
        float f;
        TextView textView = this.c;
        TextView textView2 = this.e;
        TextView textView3 = this.d;
        TextView textView4 = this.b;
        int i = this.x;
        ad0 ad0Var = this.n;
        this.r = z;
        mf0 mf0Var = this.h;
        mf0Var.setRoundRadius(bm.M(10.0f));
        if (tLObject instanceof TL_account.TL_connectedBot) {
            TL_account.TL_connectedBot tL_connectedBot = (TL_account.TL_connectedBot) tLObject;
            TLRPC.User Z1 = pk7.u1(i).Z1(Long.valueOf(tL_connectedBot.bot_id));
            ad0Var.q(Z1);
            mf0Var.setRoundRadius(bm.M(21.0f));
            mf0Var.g(Z1, ad0Var);
            textView4.setText(moc.r(Z1));
            textView3.setText(wi6.M0(2131745144, null));
            if (TLObject.hasFlag(tL_connectedBot.flags, 2)) {
                textView2.setText(wi6.a0(null, null, 2131745142, wi6.x(tL_connectedBot.date, false)));
            }
        } else if (tLObject instanceof TLRPC.TL_authorization) {
            TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) tLObject;
            mf0Var.setImageDrawable(b(42, tL_authorization));
            StringBuilder sb = new StringBuilder();
            if (tL_authorization.device_model.length() != 0) {
                sb.append(tL_authorization.device_model);
            }
            if (sb.length() == 0) {
                if (tL_authorization.platform.length() != 0) {
                    sb.append(tL_authorization.platform);
                }
                if (tL_authorization.system_version.length() != 0) {
                    if (tL_authorization.platform.length() != 0) {
                        sb.append(" ");
                    }
                    sb.append(tL_authorization.system_version);
                }
            }
            textView4.setText(sb);
            if ((tL_authorization.flags & 1) != 0) {
                setTag(Integer.valueOf(p0c.C6));
                e1 = wi6.M0(2131747419, null);
            } else {
                setTag(Integer.valueOf(p0c.u6));
                e1 = wi6.e1(tL_authorization.date_active);
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (tL_authorization.country.length() != 0) {
                spannableStringBuilder.append((CharSequence) tL_authorization.country);
            }
            if (spannableStringBuilder.length() != 0) {
                qs3 qs3Var = new qs3();
                qs3Var.b = bm.M(1.5f);
                qs3Var.c = 7.0f;
                qs3Var.d = 2.0f;
                f = 1.5f;
                spannableStringBuilder.append((CharSequence) " . ").setSpan(qs3Var, spannableStringBuilder.length() - 2, spannableStringBuilder.length() - 1, 0);
            } else {
                f = 1.5f;
            }
            spannableStringBuilder.append((CharSequence) e1);
            textView2.setText(spannableStringBuilder);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) tL_authorization.app_name);
            spannableStringBuilder2.append((CharSequence) " ").append((CharSequence) tL_authorization.app_version);
            if (tL_authorization.sim_bind_primary) {
                qs3 qs3Var2 = new qs3();
                qs3Var2.b = bm.M(f);
                qs3Var2.c = 7.0f;
                qs3Var2.d = 2.0f;
                spannableStringBuilder2.append((CharSequence) " . ").setSpan(qs3Var2, spannableStringBuilder2.length() - 2, spannableStringBuilder2.length() - 1, 0);
                int length = spannableStringBuilder2.length();
                spannableStringBuilder2.append((CharSequence) wi6.M0(2131744889, null));
                spannableStringBuilder2.setSpan(new ForegroundColorSpan(p0c.v0(null, p0c.h6, false)), length, spannableStringBuilder2.length(), 33);
            }
            textView3.setText(spannableStringBuilder2);
        } else if (tLObject instanceof TLRPC.TL_webAuthorization) {
            TLRPC.TL_webAuthorization tL_webAuthorization = (TLRPC.TL_webAuthorization) tLObject;
            TLRPC.User Z12 = pk7.u1(i).Z1(Long.valueOf(tL_webAuthorization.bot_id));
            textView4.setText(tL_webAuthorization.domain);
            if (Z12 != null) {
                ad0Var.q(Z12);
                str = moc.k(Z12, true);
                mf0Var.g(Z12, ad0Var);
            } else {
                str = "";
            }
            int i2 = p0c.u6;
            setTag(Integer.valueOf(i2));
            textView.setText(wi6.e1(tL_webAuthorization.date_active));
            r1c.X(textView, i2, null);
            StringBuilder sb2 = new StringBuilder();
            if (tL_webAuthorization.ip.length() != 0) {
                sb2.append(tL_webAuthorization.ip);
            }
            if (tL_webAuthorization.region.length() != 0) {
                if (sb2.length() != 0) {
                    sb2.append(" ");
                }
                sb2.append("— ");
                sb2.append(tL_webAuthorization.region);
            }
            textView2.setText(sb2);
            StringBuilder sb3 = new StringBuilder();
            if (!TextUtils.isEmpty(str)) {
                sb3.append(str);
            }
            if (tL_webAuthorization.browser.length() != 0) {
                if (sb3.length() != 0) {
                    sb3.append(", ");
                }
                sb3.append(tL_webAuthorization.browser);
            }
            if (tL_webAuthorization.platform.length() != 0) {
                if (sb3.length() != 0) {
                    sb3.append(", ");
                }
                sb3.append(tL_webAuthorization.platform);
            }
            textView3.setText(sb3);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        int i2 = 0;
        float f = 0.0f;
        setContentAlpha(1.0f - this.s.f(false, 0.0f));
        if (this.r) {
            if (this.a) {
                i = 49;
            } else {
                i = 72;
            }
            if (!wi6.a0) {
                f = bm.M(i);
            }
            float f2 = f;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (wi6.a0) {
                i2 = bm.M(i);
            }
            canvas.drawLine(f2, measuredHeight, measuredWidth - i2, getMeasuredHeight() - 1, p0c.h0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824);
        if (!this.a) {
            f = 70.0f;
        } else {
            f = 90.0f;
        }
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(bm.M(f) + (this.r ? 1 : 0), 1073741824));
    }
}
