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
public final class mha extends FrameLayout {
    public boolean a;
    public TextView b;
    public TextView c;
    public TextView d;
    public TextView e;
    public cg0 f;
    public cg0 h;
    public sd0 n;
    public boolean r;
    public sn s;
    public LinearLayout w;
    public int x;

    public static defpackage.vo2 a(int r20, defpackage.aqb r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mha.a(int, aqb):vo2");
    }

    public static vo2 b(int i, String str) {
        ?? tLObject = new TLObject();
        tLObject.device_model = str;
        tLObject.platform = str;
        tLObject.app_name = str;
        return a(i, tLObject);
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
        cg0 cg0Var = this.h;
        if (cg0Var != null) {
            cg0Var.setAlpha(f);
        }
        cg0 cg0Var2 = this.f;
        if (cg0Var2 != null) {
            cg0Var2.setAlpha(1.0f - f);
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
        sd0 sd0Var = this.n;
        this.r = z;
        cg0 cg0Var = this.h;
        cg0Var.setRoundRadius(nm.M(10.0f));
        if (tLObject instanceof pxb) {
            pxb pxbVar = (pxb) tLObject;
            qzc b2 = gj7.w1(i).b2(Long.valueOf(pxbVar.bot_id));
            sd0Var.p(b2);
            cg0Var.setRoundRadius(nm.M(21.0f));
            cg0Var.g(b2, sd0Var);
            textView4.setText(n6f.r(b2));
            textView3.setText(ki6.M0(2131745116, null));
            if (TLObject.hasFlag(pxbVar.flags, 2)) {
                textView2.setText(ki6.a0(null, null, 2131745114, ki6.x(pxbVar.date, false)));
            }
        } else if (tLObject instanceof aqb) {
            aqb aqbVar = (aqb) tLObject;
            cg0Var.setImageDrawable(a(42, aqbVar));
            StringBuilder sb = new StringBuilder();
            if (aqbVar.device_model.length() != 0) {
                sb.append(aqbVar.device_model);
            }
            if (sb.length() == 0) {
                if (aqbVar.platform.length() != 0) {
                    sb.append(aqbVar.platform);
                }
                if (aqbVar.system_version.length() != 0) {
                    if (aqbVar.platform.length() != 0) {
                        sb.append(" ");
                    }
                    sb.append(aqbVar.system_version);
                }
            }
            textView4.setText(sb);
            if ((aqbVar.flags & 1) != 0) {
                setTag(Integer.valueOf(aje.C6));
                e1 = ki6.M0(2131747391, null);
            } else {
                setTag(Integer.valueOf(aje.u6));
                e1 = ki6.e1(aqbVar.date_active);
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (aqbVar.country.length() != 0) {
                spannableStringBuilder.append((CharSequence) aqbVar.country);
            }
            if (spannableStringBuilder.length() != 0) {
                ct3 ct3Var = new ct3();
                ct3Var.b = nm.M(1.5f);
                ct3Var.c = 7.0f;
                ct3Var.d = 2.0f;
                f = 1.5f;
                spannableStringBuilder.append((CharSequence) " . ").setSpan(ct3Var, spannableStringBuilder.length() - 2, spannableStringBuilder.length() - 1, 0);
            } else {
                f = 1.5f;
            }
            spannableStringBuilder.append((CharSequence) e1);
            textView2.setText(spannableStringBuilder);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) aqbVar.app_name);
            spannableStringBuilder2.append((CharSequence) " ").append((CharSequence) aqbVar.app_version);
            if (aqbVar.sim_bind_primary) {
                ct3 ct3Var2 = new ct3();
                ct3Var2.b = nm.M(f);
                ct3Var2.c = 7.0f;
                ct3Var2.d = 2.0f;
                spannableStringBuilder2.append((CharSequence) " . ").setSpan(ct3Var2, spannableStringBuilder2.length() - 2, spannableStringBuilder2.length() - 1, 0);
                int length = spannableStringBuilder2.length();
                spannableStringBuilder2.append((CharSequence) ki6.M0(2131744861, null));
                spannableStringBuilder2.setSpan(new ForegroundColorSpan(aje.v0(null, aje.h6, false)), length, spannableStringBuilder2.length(), 33);
            }
            textView3.setText(spannableStringBuilder2);
        } else if (tLObject instanceof e2d) {
            e2d e2dVar = (e2d) tLObject;
            qzc b22 = gj7.w1(i).b2(Long.valueOf(e2dVar.bot_id));
            textView4.setText(e2dVar.domain);
            if (b22 != null) {
                sd0Var.p(b22);
                str = n6f.k(b22, true);
                cg0Var.g(b22, sd0Var);
            } else {
                str = "";
            }
            int i2 = aje.u6;
            setTag(Integer.valueOf(i2));
            textView.setText(ki6.e1(e2dVar.date_active));
            cke.X(textView, i2, null);
            StringBuilder sb2 = new StringBuilder();
            if (e2dVar.ip.length() != 0) {
                sb2.append(e2dVar.ip);
            }
            if (e2dVar.region.length() != 0) {
                if (sb2.length() != 0) {
                    sb2.append(" ");
                }
                sb2.append("— ");
                sb2.append(e2dVar.region);
            }
            textView2.setText(sb2);
            StringBuilder sb3 = new StringBuilder();
            if (!TextUtils.isEmpty(str)) {
                sb3.append(str);
            }
            if (e2dVar.browser.length() != 0) {
                if (sb3.length() != 0) {
                    sb3.append(", ");
                }
                sb3.append(e2dVar.browser);
            }
            if (e2dVar.platform.length() != 0) {
                if (sb3.length() != 0) {
                    sb3.append(", ");
                }
                sb3.append(e2dVar.platform);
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
            if (!ki6.a0) {
                f = nm.M(i);
            }
            float f2 = f;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (ki6.a0) {
                i2 = nm.M(i);
            }
            canvas.drawLine(f2, measuredHeight, measuredWidth - i2, getMeasuredHeight() - 1, aje.h0);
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
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(nm.M(f) + (this.r ? 1 : 0), 1073741824));
    }
}
