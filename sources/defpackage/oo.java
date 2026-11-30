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
public final class oo {
    public Parcelable a;
    public Object b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final Object f;

    public oo(TextView textView) {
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
        no noVar = (no) this.f;
        Drawable checkMarkDrawable = noVar.getCheckMarkDrawable();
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
                    mutate.setState(noVar.getDrawableState());
                }
                noVar.setCheckMarkDrawable(mutate);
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
        wtb.i("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
        return null;
    }

    public final dw9 d() {
        Map.Entry entry;
        dw9 dw9Var;
        Iterator it = ((xu9) this.f).iterator();
        do {
            tu9 tu9Var = (tu9) it;
            if (tu9Var.hasNext()) {
                entry = (Map.Entry) tu9Var.next();
                entry.getClass();
                dw9Var = (dw9) entry.getValue();
            } else {
                return null;
            }
        } while (!us5.a((String) entry.getKey(), "androidx.lifecycle.internal.SavedStateHandlesProvider"));
        return dw9Var;
    }

    public final void e(android.util.AttributeSet r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oo.e(android.util.AttributeSet, int):void");
    }

    public final void f(String str, dw9 dw9Var) {
        Object obj;
        dw9Var.getClass();
        xu9 xu9Var = (xu9) this.f;
        uu9 h = xu9Var.h(str);
        if (h != null) {
            obj = h.b;
        } else {
            uu9 uu9Var = new uu9(str, dw9Var);
            xu9Var.d++;
            uu9 uu9Var2 = xu9Var.b;
            if (uu9Var2 == null) {
                xu9Var.a = uu9Var;
                xu9Var.b = uu9Var;
            } else {
                uu9Var2.c = uu9Var;
                uu9Var.d = uu9Var2;
                xu9Var.b = uu9Var;
            }
            obj = null;
        }
        if (((dw9) obj) == null) {
            return;
        }
        kr5.i("SavedStateProvider with the given key is already registered");
    }

    public final void g() {
        if (this.e) {
            g89 g89Var = (g89) this.b;
            if (g89Var == null) {
                g89Var = new g89(this);
            }
            this.b = g89Var;
            try {
                q36.class.getDeclaredConstructor(null);
                g89 g89Var2 = (g89) this.b;
                if (g89Var2 != null) {
                    g89Var2.a.add(q36.class.getName());
                    return;
                }
                return;
            } catch (NoSuchMethodException e) {
                String simpleName = q36.class.getSimpleName();
                throw new IllegalArgumentException("Class " + simpleName + " must have default constructor in order to be automatically recreated", e);
            }
        }
        wtb.i("Can not perform this action after onSaveInstanceState");
    }

    public oo() {
        this.f = new xu9();
        this.e = true;
    }
}
