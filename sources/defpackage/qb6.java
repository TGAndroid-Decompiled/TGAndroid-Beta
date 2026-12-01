package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
public final class qb6 extends j3a {
    public final byte d;
    public final View e;

    public qb6(View view, byte b) {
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
                l3a l3aVar = ((sb6) this.e).h;
                float f = min / 100.0f;
                l3aVar.y.n(true, f);
                l3aVar.setProgress(f);
                return;
            case 1:
                if (((ph8) this.e).s.f8 > 0 && (max = Math.max(0, Math.min(((ph8) this.e).s.f8 - 1, min))) != ((ph8) this.e).s.e8) {
                    ph8 ph8Var = (ph8) this.e;
                    ph8Var.r = ph8Var.s.e8;
                    ((ph8) this.e).s.e8 = max;
                    ((ph8) this.e).s.O();
                    ((ph8) this.e).invalidate();
                    int i2 = ((ph8) this.e).s.e8;
                    ph8 ph8Var2 = (ph8) this.e;
                    if (i2 != ph8Var2.r) {
                        ph8Var2.s.x1(1);
                        return;
                    }
                    return;
                }
                return;
            default:
                ((vra) this.e).setOption(min);
                return;
        }
    }

    @Override
    public final CharSequence d() {
        switch (this.d) {
            case 1:
                StringBuilder sb = new StringBuilder(ue6.M0(2131754730, "AccDescrVideoQuality"));
                if (((ph8) this.e).s.f8 > 0) {
                    sb.append(", ");
                    sb.append(((ph8) this.e).s.e8 + 1);
                    sb.append(" / ");
                    sb.append(((ph8) this.e).s.f8);
                }
                sb.append(", ");
                sb.append(((ph8) this.e).h);
                sb.append(" – ");
                sb.append(((ph8) this.e).n);
                return sb.toString();
            case 2:
                vra vraVar = (vra) this.e;
                int i = vraVar.J;
                String[] strArr = vraVar.G;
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
                return Math.max(0, ((ph8) this.e).s.f8 - 1);
            default:
                return ((vra) this.e).G.length - 1;
        }
    }

    public final int i() {
        switch (this.d) {
            case 0:
                return mb6.c();
            case 1:
                return ((ph8) this.e).s.e8;
            default:
                return ((vra) this.e).J;
        }
    }

    @Override
    public final void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        switch (this.d) {
            case 0:
                super.onPopulateAccessibilityEvent(view, accessibilityEvent);
                StringBuilder sb = new StringBuilder(ue6.M0(2131748614, null));
                sb.append(", ");
                int c = mb6.c();
                if (c <= 0) {
                    sb.append(ue6.M0(2131748622, null));
                } else if (c >= 100) {
                    sb.append(ue6.M0(2131748621, null));
                } else {
                    sb.append(ue6.a0(null, null, 2131754844, Integer.valueOf(Math.round(c))));
                }
                accessibilityEvent.setContentDescription(sb);
                ((sb6) this.e).setContentDescription(sb);
                return;
            default:
                super.onPopulateAccessibilityEvent(view, accessibilityEvent);
                return;
        }
    }
}
