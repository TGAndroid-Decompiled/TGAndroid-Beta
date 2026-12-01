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
        nmb.g("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
        return null;
    }

    public final ky9 d() {
        Map.Entry entry;
        ky9 ky9Var;
        Iterator it = ((ex9) this.f).iterator();
        do {
            ax9 ax9Var = (ax9) it;
            if (ax9Var.hasNext()) {
                entry = (Map.Entry) ax9Var.next();
                entry.getClass();
                ky9Var = (ky9) entry.getValue();
            } else {
                return null;
            }
        } while (!uu5.a((String) entry.getKey(), "androidx.lifecycle.internal.SavedStateHandlesProvider"));
        return ky9Var;
    }

    public final void e(android.util.AttributeSet r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.no.e(android.util.AttributeSet, int):void");
    }

    public final void f(String str, ky9 ky9Var) {
        Object obj;
        ky9Var.getClass();
        ex9 ex9Var = (ex9) this.f;
        bx9 h = ex9Var.h(str);
        if (h != null) {
            obj = h.b;
        } else {
            bx9 bx9Var = new bx9(str, ky9Var);
            ex9Var.d++;
            bx9 bx9Var2 = ex9Var.b;
            if (bx9Var2 == null) {
                ex9Var.a = bx9Var;
                ex9Var.b = bx9Var;
            } else {
                bx9Var2.c = bx9Var;
                bx9Var.d = bx9Var2;
                ex9Var.b = bx9Var;
            }
            obj = null;
        }
        if (((ky9) obj) == null) {
            return;
        }
        te6.j("SavedStateProvider with the given key is already registered");
    }

    public final void g() {
        if (this.e) {
            la9 la9Var = (la9) this.b;
            if (la9Var == null) {
                la9Var = new la9(this);
            }
            this.b = la9Var;
            try {
                q56.class.getDeclaredConstructor(null);
                la9 la9Var2 = (la9) this.b;
                if (la9Var2 != null) {
                    la9Var2.a.add(q56.class.getName());
                    return;
                }
                return;
            } catch (NoSuchMethodException e) {
                String simpleName = q56.class.getSimpleName();
                throw new IllegalArgumentException("Class " + simpleName + " must have default constructor in order to be automatically recreated", e);
            }
        }
        nmb.g("Can not perform this action after onSaveInstanceState");
    }

    public no() {
        this.f = new ex9();
        this.e = true;
    }
}
