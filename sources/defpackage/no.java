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
public final class no {
    public Parcelable a;
    public Object b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final Object f;

    public no(TextView textView) {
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
        mo moVar = (mo) this.f;
        Drawable checkMarkDrawable = moVar.getCheckMarkDrawable();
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
                    mutate.setState(moVar.getDrawableState());
                }
                moVar.setCheckMarkDrawable(mutate);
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
        qmb.g("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
        return null;
    }

    public final ny9 d() {
        Map.Entry entry;
        ny9 ny9Var;
        Iterator it = ((hx9) this.f).iterator();
        do {
            dx9 dx9Var = (dx9) it;
            if (dx9Var.hasNext()) {
                entry = (Map.Entry) dx9Var.next();
                entry.getClass();
                ny9Var = (ny9) entry.getValue();
            } else {
                return null;
            }
        } while (!vu5.a((String) entry.getKey(), "androidx.lifecycle.internal.SavedStateHandlesProvider"));
        return ny9Var;
    }

    public final void e(android.util.AttributeSet r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.no.e(android.util.AttributeSet, int):void");
    }

    public final void f(String str, ny9 ny9Var) {
        Object obj;
        ny9Var.getClass();
        hx9 hx9Var = (hx9) this.f;
        ex9 h = hx9Var.h(str);
        if (h != null) {
            obj = h.b;
        } else {
            ex9 ex9Var = new ex9(str, ny9Var);
            hx9Var.d++;
            ex9 ex9Var2 = hx9Var.b;
            if (ex9Var2 == null) {
                hx9Var.a = ex9Var;
                hx9Var.b = ex9Var;
            } else {
                ex9Var2.c = ex9Var;
                ex9Var.d = ex9Var2;
                hx9Var.b = ex9Var;
            }
            obj = null;
        }
        if (((ny9) obj) == null) {
            return;
        }
        ue6.j("SavedStateProvider with the given key is already registered");
    }

    public final void g() {
        if (this.e) {
            oa9 oa9Var = (oa9) this.b;
            if (oa9Var == null) {
                oa9Var = new oa9(this);
            }
            this.b = oa9Var;
            try {
                r56.class.getDeclaredConstructor(null);
                oa9 oa9Var2 = (oa9) this.b;
                if (oa9Var2 != null) {
                    oa9Var2.a.add(r56.class.getName());
                    return;
                }
                return;
            } catch (NoSuchMethodException e) {
                String simpleName = r56.class.getSimpleName();
                throw new IllegalArgumentException("Class " + simpleName + " must have default constructor in order to be automatically recreated", e);
            }
        }
        qmb.g("Can not perform this action after onSaveInstanceState");
    }

    public no() {
        this.f = new hx9();
        this.e = true;
    }
}
