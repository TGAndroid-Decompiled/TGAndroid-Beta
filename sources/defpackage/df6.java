package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
public final class df6 extends r7a {
    public final byte d;
    public final View e;

    public df6(View view, byte b) {
        this.d = b;
        this.e = view;
    }

    @Override
    public final boolean a() {
        if (i() > 0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean b() {
        if (i() < h()) {
            return true;
        }
        return false;
    }

    @Override
    public final void c(boolean z) {
        int i;
        int max;
        switch (this.d) {
            case 0:
                i = 5;
                break;
            default:
                i = 1;
                break;
        }
        if (z) {
            i *= -1;
        }
        int min = Math.min(h(), Math.max(0, i() + i));
        switch (this.d) {
            case 0:
                t7a t7aVar = ((ff6) this.e).h;
                float f = min / 100.0f;
                t7aVar.y.k(true, f);
                t7aVar.setProgress(f);
                return;
            case 1:
                if (((am8) this.e).s.g8 > 0 && (max = Math.max(0, Math.min(((am8) this.e).s.g8 - 1, min))) != ((am8) this.e).s.f8) {
                    am8 am8Var = (am8) this.e;
                    am8Var.r = am8Var.s.f8;
                    ((am8) this.e).s.f8 = max;
                    ((am8) this.e).s.O();
                    ((am8) this.e).invalidate();
                    int i2 = ((am8) this.e).s.f8;
                    am8 am8Var2 = (am8) this.e;
                    if (i2 != am8Var2.r) {
                        am8Var2.s.x1(1);
                        return;
                    }
                    return;
                }
                return;
            default:
                ((qwa) this.e).setOption(min);
                return;
        }
    }

    @Override
    public final CharSequence d() {
        switch (this.d) {
            case 1:
                StringBuilder sb = new StringBuilder(ii6.M0(2131754730, "AccDescrVideoQuality"));
                if (((am8) this.e).s.g8 > 0) {
                    sb.append(", ");
                    sb.append(((am8) this.e).s.f8 + 1);
                    sb.append(" / ");
                    sb.append(((am8) this.e).s.g8);
                }
                sb.append(", ");
                sb.append(((am8) this.e).h);
                sb.append(" – ");
                sb.append(((am8) this.e).n);
                return sb.toString();
            case 2:
                qwa qwaVar = (qwa) this.e;
                int i = qwaVar.J;
                String[] strArr = qwaVar.G;
                if (i < strArr.length) {
                    return strArr[i];
                }
                return null;
            default:
                return super.d();
        }
    }

    @Override
    public final void e(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
        switch (this.d) {
            case 0:
                super.e(view, accessibilityNodeInfo);
                accessibilityNodeInfo.setEnabled(true);
                return;
            default:
                super.e(view, accessibilityNodeInfo);
                return;
        }
    }

    public final int h() {
        switch (this.d) {
            case 0:
                return 100;
            case 1:
                return Math.max(0, ((am8) this.e).s.g8 - 1);
            default:
                return ((qwa) this.e).G.length - 1;
        }
    }

    public final int i() {
        switch (this.d) {
            case 0:
                return ze6.c();
            case 1:
                return ((am8) this.e).s.f8;
            default:
                return ((qwa) this.e).J;
        }
    }

    @Override
    public final void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        switch (this.d) {
            case 0:
                super.onPopulateAccessibilityEvent(view, accessibilityEvent);
                StringBuilder sb = new StringBuilder(ii6.M0(2131748586, null));
                sb.append(", ");
                int c = ze6.c();
                if (c <= 0) {
                    sb.append(ii6.M0(2131748594, null));
                } else if (c >= 100) {
                    sb.append(ii6.M0(2131748593, null));
                } else {
                    sb.append(ii6.a0(null, null, 2131754844, Integer.valueOf(Math.round(c))));
                }
                accessibilityEvent.setContentDescription(sb);
                ((ff6) this.e).setContentDescription(sb);
                return;
            default:
                super.onPopulateAccessibilityEvent(view, accessibilityEvent);
                return;
        }
    }
}
