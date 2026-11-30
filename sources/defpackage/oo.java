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
        llb.g("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
        return null;
    }

    public final lx9 d() {
        Map.Entry entry;
        lx9 lx9Var;
        Iterator it = ((fw9) this.f).iterator();
        do {
            bw9 bw9Var = (bw9) it;
            if (bw9Var.hasNext()) {
                entry = (Map.Entry) bw9Var.next();
                entry.getClass();
                lx9Var = (lx9) entry.getValue();
            } else {
                return null;
            }
        } while (!xt5.a((String) entry.getKey(), "androidx.lifecycle.internal.SavedStateHandlesProvider"));
        return lx9Var;
    }

    public final void e(android.util.AttributeSet r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oo.e(android.util.AttributeSet, int):void");
    }

    public final void f(String str, lx9 lx9Var) {
        Object obj;
        lx9Var.getClass();
        fw9 fw9Var = (fw9) this.f;
        cw9 h = fw9Var.h(str);
        if (h != null) {
            obj = h.b;
        } else {
            cw9 cw9Var = new cw9(str, lx9Var);
            fw9Var.d++;
            cw9 cw9Var2 = fw9Var.b;
            if (cw9Var2 == null) {
                fw9Var.a = cw9Var;
                fw9Var.b = cw9Var;
            } else {
                cw9Var2.c = cw9Var;
                cw9Var.d = cw9Var2;
                fw9Var.b = cw9Var;
            }
            obj = null;
        }
        if (((lx9) obj) == null) {
            return;
        }
        wd6.i("SavedStateProvider with the given key is already registered");
    }

    public final void g() {
        if (this.e) {
            m99 m99Var = (m99) this.b;
            if (m99Var == null) {
                m99Var = new m99(this);
            }
            this.b = m99Var;
            try {
                t46.class.getDeclaredConstructor(null);
                m99 m99Var2 = (m99) this.b;
                if (m99Var2 != null) {
                    m99Var2.a.add(t46.class.getName());
                    return;
                }
                return;
            } catch (NoSuchMethodException e) {
                String simpleName = t46.class.getSimpleName();
                throw new IllegalArgumentException("Class " + simpleName + " must have default constructor in order to be automatically recreated", e);
            }
        }
        llb.g("Can not perform this action after onSaveInstanceState");
    }

    public oo() {
        this.f = new fw9();
        this.e = true;
    }
}
