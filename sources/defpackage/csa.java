package defpackage;

import android.graphics.Canvas;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class csa extends FrameLayout {
    public boolean a;
    public TextView b;
    public TextView c;
    public TextView d;
    public TextView e;
    public yg0 f;
    public yg0 h;
    public le0 n;
    public boolean r;
    public io s;
    public LinearLayout w;
    public int x;

    public static sr2 a(int i, String str) {
        TLRPC.TL_authorization tL_authorization = new TLRPC.TL_authorization();
        tL_authorization.device_model = str;
        tL_authorization.platform = str;
        tL_authorization.app_name = str;
        return b(i, tL_authorization);
    }

    public static defpackage.sr2 b(int r20, org.telegram.tgnet.TLRPC.TL_authorization r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.csa.b(int, org.telegram.tgnet.TLRPC$TL_authorization):sr2");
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
        yg0 yg0Var = this.h;
        if (yg0Var != null) {
            yg0Var.setAlpha(f);
        }
        yg0 yg0Var2 = this.f;
        if (yg0Var2 != null) {
            yg0Var2.setAlpha(1.0f - f);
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
        le0 le0Var = this.n;
        this.r = z;
        yg0 yg0Var = this.h;
        yg0Var.setRoundRadius(cn.M(10.0f));
        if (tLObject instanceof TL_account.TL_connectedBot) {
            TL_account.TL_connectedBot tL_connectedBot = (TL_account.TL_connectedBot) tLObject;
            TLRPC.User a2 = pq7.v1(i).a2(Long.valueOf(tL_connectedBot.bot_id));
            le0Var.q(a2);
            yg0Var.setRoundRadius(cn.M(21.0f));
            yg0Var.g(a2, le0Var);
            textView4.setText(uwc.r(a2));
            textView3.setText(xo6.M0(2131745113, null));
            if (TLObject.hasFlag(tL_connectedBot.flags, 2)) {
                textView2.setText(xo6.a0(null, null, 2131745111, xo6.x(tL_connectedBot.date, false)));
            }
        } else if (tLObject instanceof TLRPC.TL_authorization) {
            TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) tLObject;
            yg0Var.setImageDrawable(b(42, tL_authorization));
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
                setTag(Integer.valueOf(l8c.C6));
                e1 = xo6.M0(2131747388, null);
            } else {
                setTag(Integer.valueOf(l8c.u6));
                e1 = xo6.e1(tL_authorization.date_active);
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (tL_authorization.country.length() != 0) {
                spannableStringBuilder.append((CharSequence) tL_authorization.country);
            }
            if (spannableStringBuilder.length() != 0) {
                kw3 kw3Var = new kw3();
                kw3Var.b = cn.M(1.5f);
                kw3Var.c = 7.0f;
                kw3Var.d = 2.0f;
                f = 1.5f;
                spannableStringBuilder.append((CharSequence) " . ").setSpan(kw3Var, spannableStringBuilder.length() - 2, spannableStringBuilder.length() - 1, 0);
            } else {
                f = 1.5f;
            }
            spannableStringBuilder.append((CharSequence) e1);
            textView2.setText(spannableStringBuilder);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) tL_authorization.app_name);
            spannableStringBuilder2.append((CharSequence) " ").append((CharSequence) tL_authorization.app_version);
            if (tL_authorization.sim_bind_primary) {
                kw3 kw3Var2 = new kw3();
                kw3Var2.b = cn.M(f);
                kw3Var2.c = 7.0f;
                kw3Var2.d = 2.0f;
                spannableStringBuilder2.append((CharSequence) " . ").setSpan(kw3Var2, spannableStringBuilder2.length() - 2, spannableStringBuilder2.length() - 1, 0);
                int length = spannableStringBuilder2.length();
                spannableStringBuilder2.append((CharSequence) xo6.M0(2131744858, null));
                spannableStringBuilder2.setSpan(new ForegroundColorSpan(l8c.v0(null, l8c.h6, false)), length, spannableStringBuilder2.length(), 33);
            }
            textView3.setText(spannableStringBuilder2);
        } else if (tLObject instanceof TLRPC.TL_webAuthorization) {
            TLRPC.TL_webAuthorization tL_webAuthorization = (TLRPC.TL_webAuthorization) tLObject;
            TLRPC.User a22 = pq7.v1(i).a2(Long.valueOf(tL_webAuthorization.bot_id));
            textView4.setText(tL_webAuthorization.domain);
            if (a22 != null) {
                le0Var.q(a22);
                str = uwc.k(a22, true);
                yg0Var.g(a22, le0Var);
            } else {
                str = "";
            }
            int i2 = l8c.u6;
            setTag(Integer.valueOf(i2));
            textView.setText(xo6.e1(tL_webAuthorization.date_active));
            n9c.X(textView, i2, null);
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
            if (!xo6.a0) {
                f = cn.M(i);
            }
            float f2 = f;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (xo6.a0) {
                i2 = cn.M(i);
            }
            canvas.drawLine(f2, measuredHeight, measuredWidth - i2, getMeasuredHeight() - 1, l8c.h0);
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
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(cn.M(f) + (this.r ? 1 : 0), 1073741824));
    }
}
