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
public final class ura extends FrameLayout {
    public boolean a;
    public TextView b;
    public TextView c;
    public TextView d;
    public TextView e;
    public vg0 f;
    public vg0 h;
    public je0 n;
    public boolean r;
    public go s;
    public LinearLayout w;
    public int x;

    public static kr2 a(int i, String str) {
        TLRPC.TL_authorization tL_authorization = new TLRPC.TL_authorization();
        tL_authorization.device_model = str;
        tL_authorization.platform = str;
        tL_authorization.app_name = str;
        return b(i, tL_authorization);
    }

    public static defpackage.kr2 b(int r20, org.telegram.tgnet.TLRPC.TL_authorization r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ura.b(int, org.telegram.tgnet.TLRPC$TL_authorization):kr2");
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
        vg0 vg0Var = this.h;
        if (vg0Var != null) {
            vg0Var.setAlpha(f);
        }
        vg0 vg0Var2 = this.f;
        if (vg0Var2 != null) {
            vg0Var2.setAlpha(1.0f - f);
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
        je0 je0Var = this.n;
        this.r = z;
        vg0 vg0Var = this.h;
        vg0Var.setRoundRadius(an.M(10.0f));
        if (tLObject instanceof TL_account.TL_connectedBot) {
            TL_account.TL_connectedBot tL_connectedBot = (TL_account.TL_connectedBot) tLObject;
            TLRPC.User b2 = kq7.w1(i).b2(Long.valueOf(tL_connectedBot.bot_id));
            je0Var.q(b2);
            vg0Var.setRoundRadius(an.M(21.0f));
            vg0Var.g(b2, je0Var);
            textView4.setText(zfe.r(b2));
            textView3.setText(qo6.M0(2131745116, null));
            if (TLObject.hasFlag(tL_connectedBot.flags, 2)) {
                textView2.setText(qo6.a0(null, null, 2131745114, qo6.x(tL_connectedBot.date, false)));
            }
        } else if (tLObject instanceof TLRPC.TL_authorization) {
            TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) tLObject;
            vg0Var.setImageDrawable(b(42, tL_authorization));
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
                setTag(Integer.valueOf(ord.C6));
                e1 = qo6.M0(2131747391, null);
            } else {
                setTag(Integer.valueOf(ord.u6));
                e1 = qo6.e1(tL_authorization.date_active);
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (tL_authorization.country.length() != 0) {
                spannableStringBuilder.append((CharSequence) tL_authorization.country);
            }
            if (spannableStringBuilder.length() != 0) {
                ew3 ew3Var = new ew3();
                ew3Var.b = an.M(1.5f);
                ew3Var.c = 7.0f;
                ew3Var.d = 2.0f;
                f = 1.5f;
                spannableStringBuilder.append((CharSequence) " . ").setSpan(ew3Var, spannableStringBuilder.length() - 2, spannableStringBuilder.length() - 1, 0);
            } else {
                f = 1.5f;
            }
            spannableStringBuilder.append((CharSequence) e1);
            textView2.setText(spannableStringBuilder);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) tL_authorization.app_name);
            spannableStringBuilder2.append((CharSequence) " ").append((CharSequence) tL_authorization.app_version);
            if (tL_authorization.sim_bind_primary) {
                ew3 ew3Var2 = new ew3();
                ew3Var2.b = an.M(f);
                ew3Var2.c = 7.0f;
                ew3Var2.d = 2.0f;
                spannableStringBuilder2.append((CharSequence) " . ").setSpan(ew3Var2, spannableStringBuilder2.length() - 2, spannableStringBuilder2.length() - 1, 0);
                int length = spannableStringBuilder2.length();
                spannableStringBuilder2.append((CharSequence) qo6.M0(2131744861, null));
                spannableStringBuilder2.setSpan(new ForegroundColorSpan(ord.v0(null, ord.h6, false)), length, spannableStringBuilder2.length(), 33);
            }
            textView3.setText(spannableStringBuilder2);
        } else if (tLObject instanceof TLRPC.TL_webAuthorization) {
            TLRPC.TL_webAuthorization tL_webAuthorization = (TLRPC.TL_webAuthorization) tLObject;
            TLRPC.User b22 = kq7.w1(i).b2(Long.valueOf(tL_webAuthorization.bot_id));
            textView4.setText(tL_webAuthorization.domain);
            if (b22 != null) {
                je0Var.q(b22);
                str = zfe.k(b22, true);
                vg0Var.g(b22, je0Var);
            } else {
                str = "";
            }
            int i2 = ord.u6;
            setTag(Integer.valueOf(i2));
            textView.setText(qo6.e1(tL_webAuthorization.date_active));
            qsd.X(textView, i2, null);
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
            if (!qo6.a0) {
                f = an.M(i);
            }
            float f2 = f;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (qo6.a0) {
                i2 = an.M(i);
            }
            canvas.drawLine(f2, measuredHeight, measuredWidth - i2, getMeasuredHeight() - 1, ord.h0);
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
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(an.M(f) + (this.r ? 1 : 0), 1073741824));
    }
}
