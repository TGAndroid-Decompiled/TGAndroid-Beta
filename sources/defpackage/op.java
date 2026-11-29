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
public final class op {
    public Parcelable a;
    public Object b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final Object f;

    public op(TextView textView) {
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
        np npVar = (np) this.f;
        Drawable checkMarkDrawable = npVar.getCheckMarkDrawable();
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
                    mutate.setState(npVar.getDrawableState());
                }
                npVar.setCheckMarkDrawable(mutate);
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
        okb.g("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
        return null;
    }

    public final nw9 d() {
        Map.Entry entry;
        nw9 nw9Var;
        Iterator it = ((hv9) this.f).iterator();
        do {
            dv9 dv9Var = (dv9) it;
            if (dv9Var.hasNext()) {
                entry = (Map.Entry) dv9Var.next();
                entry.getClass();
                nw9Var = (nw9) entry.getValue();
            } else {
                return null;
            }
        } while (!pt5.a((String) entry.getKey(), "androidx.lifecycle.internal.SavedStateHandlesProvider"));
        return nw9Var;
    }

    public final void e(android.util.AttributeSet r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.op.e(android.util.AttributeSet, int):void");
    }

    public final void f(String str, nw9 nw9Var) {
        Object obj;
        nw9Var.getClass();
        hv9 hv9Var = (hv9) this.f;
        ev9 h = hv9Var.h(str);
        if (h != null) {
            obj = h.b;
        } else {
            ev9 ev9Var = new ev9(str, nw9Var);
            hv9Var.d++;
            ev9 ev9Var2 = hv9Var.b;
            if (ev9Var2 == null) {
                hv9Var.a = ev9Var;
                hv9Var.b = ev9Var;
            } else {
                ev9Var2.c = ev9Var;
                ev9Var.d = ev9Var2;
                hv9Var.b = ev9Var;
            }
            obj = null;
        }
        if (((nw9) obj) == null) {
            return;
        }
        no5.i("SavedStateProvider with the given key is already registered");
    }

    public final void g() {
        if (this.e) {
            n89 n89Var = (n89) this.b;
            if (n89Var == null) {
                n89Var = new n89(this);
            }
            this.b = n89Var;
            try {
                l46.class.getDeclaredConstructor(null);
                n89 n89Var2 = (n89) this.b;
                if (n89Var2 != null) {
                    n89Var2.a.add(l46.class.getName());
                    return;
                }
                return;
            } catch (NoSuchMethodException e) {
                String simpleName = l46.class.getSimpleName();
                throw new IllegalArgumentException("Class " + simpleName + " must have default constructor in order to be automatically recreated", e);
            }
        }
        okb.g("Can not perform this action after onSaveInstanceState");
    }

    public op() {
        this.f = new hv9();
        this.e = true;
    }
}
