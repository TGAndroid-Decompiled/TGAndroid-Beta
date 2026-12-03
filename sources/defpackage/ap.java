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
public final class ap {
    public Parcelable a;
    public Object b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final Object f;

    public ap(TextView textView) {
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
        zo zoVar = (zo) this.f;
        Drawable checkMarkDrawable = zoVar.getCheckMarkDrawable();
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
                    mutate.setState(zoVar.getDrawableState());
                }
                zoVar.setCheckMarkDrawable(mutate);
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
        jnb.g("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
        return null;
    }

    public final dz9 d() {
        Map.Entry entry;
        dz9 dz9Var;
        Iterator it = ((xx9) this.f).iterator();
        do {
            tx9 tx9Var = (tx9) it;
            if (tx9Var.hasNext()) {
                entry = (Map.Entry) tx9Var.next();
                entry.getClass();
                dz9Var = (dz9) entry.getValue();
            } else {
                return null;
            }
        } while (!ov5.a((String) entry.getKey(), "androidx.lifecycle.internal.SavedStateHandlesProvider"));
        return dz9Var;
    }

    public final void e(android.util.AttributeSet r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ap.e(android.util.AttributeSet, int):void");
    }

    public final void f(String str, dz9 dz9Var) {
        Object obj;
        dz9Var.getClass();
        xx9 xx9Var = (xx9) this.f;
        ux9 h = xx9Var.h(str);
        if (h != null) {
            obj = h.b;
        } else {
            ux9 ux9Var = new ux9(str, dz9Var);
            xx9Var.d++;
            ux9 ux9Var2 = xx9Var.b;
            if (ux9Var2 == null) {
                xx9Var.a = ux9Var;
                xx9Var.b = ux9Var;
            } else {
                ux9Var2.c = ux9Var;
                ux9Var.d = ux9Var2;
                xx9Var.b = ux9Var;
            }
            obj = null;
        }
        if (((dz9) obj) == null) {
            return;
        }
        nf6.i("SavedStateProvider with the given key is already registered");
    }

    public final void g() {
        if (this.e) {
            gb9 gb9Var = (gb9) this.b;
            if (gb9Var == null) {
                gb9Var = new gb9(this);
            }
            this.b = gb9Var;
            try {
                k66.class.getDeclaredConstructor(null);
                gb9 gb9Var2 = (gb9) this.b;
                if (gb9Var2 != null) {
                    gb9Var2.a.add(k66.class.getName());
                    return;
                }
                return;
            } catch (NoSuchMethodException e) {
                String simpleName = k66.class.getSimpleName();
                throw new IllegalArgumentException("Class " + simpleName + " must have default constructor in order to be automatically recreated", e);
            }
        }
        jnb.g("Can not perform this action after onSaveInstanceState");
    }

    public ap() {
        this.f = new xx9();
        this.e = true;
    }
}
