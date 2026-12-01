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
        rmb.g("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
        return null;
    }

    public final oy9 d() {
        Map.Entry entry;
        oy9 oy9Var;
        Iterator it = ((ix9) this.f).iterator();
        do {
            ex9 ex9Var = (ex9) it;
            if (ex9Var.hasNext()) {
                entry = (Map.Entry) ex9Var.next();
                entry.getClass();
                oy9Var = (oy9) entry.getValue();
            } else {
                return null;
            }
        } while (!uu5.a((String) entry.getKey(), "androidx.lifecycle.internal.SavedStateHandlesProvider"));
        return oy9Var;
    }

    public final void e(android.util.AttributeSet r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.no.e(android.util.AttributeSet, int):void");
    }

    public final void f(String str, oy9 oy9Var) {
        Object obj;
        oy9Var.getClass();
        ix9 ix9Var = (ix9) this.f;
        fx9 h = ix9Var.h(str);
        if (h != null) {
            obj = h.b;
        } else {
            fx9 fx9Var = new fx9(str, oy9Var);
            ix9Var.d++;
            fx9 fx9Var2 = ix9Var.b;
            if (fx9Var2 == null) {
                ix9Var.a = fx9Var;
                ix9Var.b = fx9Var;
            } else {
                fx9Var2.c = fx9Var;
                fx9Var.d = fx9Var2;
                ix9Var.b = fx9Var;
            }
            obj = null;
        }
        if (((oy9) obj) == null) {
            return;
        }
        te6.i("SavedStateProvider with the given key is already registered");
    }

    public final void g() {
        if (this.e) {
            pa9 pa9Var = (pa9) this.b;
            if (pa9Var == null) {
                pa9Var = new pa9(this);
            }
            this.b = pa9Var;
            try {
                q56.class.getDeclaredConstructor(null);
                pa9 pa9Var2 = (pa9) this.b;
                if (pa9Var2 != null) {
                    pa9Var2.a.add(q56.class.getName());
                    return;
                }
                return;
            } catch (NoSuchMethodException e) {
                String simpleName = q56.class.getSimpleName();
                throw new IllegalArgumentException("Class " + simpleName + " must have default constructor in order to be automatically recreated", e);
            }
        }
        rmb.g("Can not perform this action after onSaveInstanceState");
    }

    public no() {
        this.f = new ix9();
        this.e = true;
    }
}
