package defpackage;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.widget.CompoundButton;
import android.widget.TextView;
import java.util.Iterator;
import java.util.Map;
public final class bp {
    public Parcelable a;
    public Object b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final Object f;

    public bp(TextView textView) {
        this.a = null;
        this.b = null;
        this.c = false;
        this.d = false;
        this.f = textView;
    }

    public final void a() {
        CompoundButton compoundButton = (CompoundButton) this.f;
        Drawable buttonDrawable = compoundButton.getButtonDrawable();
        if (buttonDrawable != null) {
            if (this.c || this.d) {
                Drawable mutate = buttonDrawable.mutate();
                if (this.c) {
                    mutate.setTintList((ColorStateList) this.a);
                }
                if (this.d) {
                    mutate.setTintMode((PorterDuff.Mode) this.b);
                }
                if (mutate.isStateful()) {
                    mutate.setState(compoundButton.getDrawableState());
                }
                compoundButton.setButtonDrawable(mutate);
            }
        }
    }

    public final void b() {
        ap apVar = (ap) this.f;
        Drawable checkMarkDrawable = apVar.getCheckMarkDrawable();
        if (checkMarkDrawable != null) {
            if (this.c || this.d) {
                Drawable mutate = checkMarkDrawable.mutate();
                if (this.c) {
                    mutate.setTintList((ColorStateList) this.a);
                }
                if (this.d) {
                    mutate.setTintMode((PorterDuff.Mode) this.b);
                }
                if (mutate.isStateful()) {
                    mutate.setState(apVar.getDrawableState());
                }
                apVar.setCheckMarkDrawable(mutate);
            }
        }
    }

    public final Bundle c(String str) {
        if (this.d) {
            Bundle bundle = (Bundle) this.a;
            if (bundle == null) {
                return null;
            }
            Bundle bundle2 = bundle.getBundle(str);
            Bundle bundle3 = (Bundle) this.a;
            if (bundle3 != null) {
                bundle3.remove(str);
            }
            Bundle bundle4 = (Bundle) this.a;
            if (bundle4 != null && !bundle4.isEmpty()) {
                return bundle2;
            }
            this.a = null;
            return bundle2;
        }
        knb.g("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
        return null;
    }

    public final ez9 d() {
        Map.Entry entry;
        ez9 ez9Var;
        Iterator it = ((yx9) this.f).iterator();
        do {
            ux9 ux9Var = (ux9) it;
            if (ux9Var.hasNext()) {
                entry = (Map.Entry) ux9Var.next();
                entry.getClass();
                ez9Var = (ez9) entry.getValue();
            } else {
                return null;
            }
        } while (!qv5.a((String) entry.getKey(), "androidx.lifecycle.internal.SavedStateHandlesProvider"));
        return ez9Var;
    }

    public final void e(android.util.AttributeSet r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bp.e(android.util.AttributeSet, int):void");
    }

    public final void f(String str, ez9 ez9Var) {
        Object obj;
        ez9Var.getClass();
        yx9 yx9Var = (yx9) this.f;
        vx9 h = yx9Var.h(str);
        if (h != null) {
            obj = h.b;
        } else {
            vx9 vx9Var = new vx9(str, ez9Var);
            yx9Var.d++;
            vx9 vx9Var2 = yx9Var.b;
            if (vx9Var2 == null) {
                yx9Var.a = vx9Var;
                yx9Var.b = vx9Var;
            } else {
                vx9Var2.c = vx9Var;
                vx9Var.d = vx9Var2;
                yx9Var.b = vx9Var;
            }
            obj = null;
        }
        if (((ez9) obj) == null) {
            return;
        }
        pf6.i("SavedStateProvider with the given key is already registered");
    }

    public final void g() {
        if (this.e) {
            hb9 hb9Var = (hb9) this.b;
            if (hb9Var == null) {
                hb9Var = new hb9(this);
            }
            this.b = hb9Var;
            try {
                m66.class.getDeclaredConstructor(null);
                hb9 hb9Var2 = (hb9) this.b;
                if (hb9Var2 != null) {
                    hb9Var2.a.add(m66.class.getName());
                    return;
                }
                return;
            } catch (NoSuchMethodException e) {
                String simpleName = m66.class.getSimpleName();
                throw new IllegalArgumentException("Class " + simpleName + " must have default constructor in order to be automatically recreated", e);
            }
        }
        knb.g("Can not perform this action after onSaveInstanceState");
    }

    public bp() {
        this.f = new yx9();
        this.e = true;
    }
}
