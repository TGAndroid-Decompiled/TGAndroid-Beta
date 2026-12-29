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
public final class gja extends FrameLayout {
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

    public static defpackage.wo2 a(int r20, defpackage.isb r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gja.a(int, isb):wo2");
    }

    public static wo2 b(int i, String str) {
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
        if (tLObject instanceof xzb) {
            xzb xzbVar = (xzb) tLObject;
            k2d b2 = mk7.w1(i).b2(Long.valueOf(xzbVar.bot_id));
            sd0Var.p(b2);
            cg0Var.setRoundRadius(nm.M(21.0f));
            cg0Var.g(b2, sd0Var);
            textView4.setText(faf.r(b2));
            textView3.setText(fj6.M0(2131745083, null));
            if (TLObject.hasFlag(xzbVar.flags, 2)) {
                textView2.setText(fj6.a0(null, null, 2131745081, fj6.x(xzbVar.date, false)));
            }
        } else if (tLObject instanceof isb) {
            isb isbVar = (isb) tLObject;
            cg0Var.setImageDrawable(a(42, isbVar));
            StringBuilder sb = new StringBuilder();
            if (isbVar.device_model.length() != 0) {
                sb.append(isbVar.device_model);
            }
            if (sb.length() == 0) {
                if (isbVar.platform.length() != 0) {
                    sb.append(isbVar.platform);
                }
                if (isbVar.system_version.length() != 0) {
                    if (isbVar.platform.length() != 0) {
                        sb.append(" ");
                    }
                    sb.append(isbVar.system_version);
                }
            }
            textView4.setText(sb);
            if ((isbVar.flags & 1) != 0) {
                setTag(Integer.valueOf(yle.C6));
                e1 = fj6.M0(2131747358, null);
            } else {
                setTag(Integer.valueOf(yle.u6));
                e1 = fj6.e1(isbVar.date_active);
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (isbVar.country.length() != 0) {
                spannableStringBuilder.append((CharSequence) isbVar.country);
            }
            if (spannableStringBuilder.length() != 0) {
                dt3 dt3Var = new dt3();
                dt3Var.b = nm.M(1.5f);
                dt3Var.c = 7.0f;
                dt3Var.d = 2.0f;
                f = 1.5f;
                spannableStringBuilder.append((CharSequence) " . ").setSpan(dt3Var, spannableStringBuilder.length() - 2, spannableStringBuilder.length() - 1, 0);
            } else {
                f = 1.5f;
            }
            spannableStringBuilder.append((CharSequence) e1);
            textView2.setText(spannableStringBuilder);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) isbVar.app_name);
            spannableStringBuilder2.append((CharSequence) " ").append((CharSequence) isbVar.app_version);
            if (isbVar.sim_bind_primary) {
                dt3 dt3Var2 = new dt3();
                dt3Var2.b = nm.M(f);
                dt3Var2.c = 7.0f;
                dt3Var2.d = 2.0f;
                spannableStringBuilder2.append((CharSequence) " . ").setSpan(dt3Var2, spannableStringBuilder2.length() - 2, spannableStringBuilder2.length() - 1, 0);
                int length = spannableStringBuilder2.length();
                spannableStringBuilder2.append((CharSequence) fj6.M0(2131744828, null));
                spannableStringBuilder2.setSpan(new ForegroundColorSpan(yle.v0(null, yle.h6, false)), length, spannableStringBuilder2.length(), 33);
            }
            textView3.setText(spannableStringBuilder2);
        } else if (tLObject instanceof y4d) {
            y4d y4dVar = (y4d) tLObject;
            k2d b22 = mk7.w1(i).b2(Long.valueOf(y4dVar.bot_id));
            textView4.setText(y4dVar.domain);
            if (b22 != null) {
                sd0Var.p(b22);
                str = faf.k(b22, true);
                cg0Var.g(b22, sd0Var);
            } else {
                str = "";
            }
            int i2 = yle.u6;
            setTag(Integer.valueOf(i2));
            textView.setText(fj6.e1(y4dVar.date_active));
            ane.X(textView, i2, null);
            StringBuilder sb2 = new StringBuilder();
            if (y4dVar.ip.length() != 0) {
                sb2.append(y4dVar.ip);
            }
            if (y4dVar.region.length() != 0) {
                if (sb2.length() != 0) {
                    sb2.append(" ");
                }
                sb2.append("— ");
                sb2.append(y4dVar.region);
            }
            textView2.setText(sb2);
            StringBuilder sb3 = new StringBuilder();
            if (!TextUtils.isEmpty(str)) {
                sb3.append(str);
            }
            if (y4dVar.browser.length() != 0) {
                if (sb3.length() != 0) {
                    sb3.append(", ");
                }
                sb3.append(y4dVar.browser);
            }
            if (y4dVar.platform.length() != 0) {
                if (sb3.length() != 0) {
                    sb3.append(", ");
                }
                sb3.append(y4dVar.platform);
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
            if (!fj6.a0) {
                f = nm.M(i);
            }
            float f2 = f;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (fj6.a0) {
                i2 = nm.M(i);
            }
            canvas.drawLine(f2, measuredHeight, measuredWidth - i2, getMeasuredHeight() - 1, yle.h0);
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
