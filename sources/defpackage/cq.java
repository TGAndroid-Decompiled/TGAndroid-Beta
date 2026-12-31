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
public final class cq {
    public Parcelable a;
    public Object b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final Object f;

    public cq(TextView textView) {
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
        bq bqVar = (bq) this.f;
        Drawable checkMarkDrawable = bqVar.getCheckMarkDrawable();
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
                    mutate.setState(bqVar.getDrawableState());
                }
                bqVar.setCheckMarkDrawable(mutate);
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
        une.b("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
        return null;
    }

    public final wx9 d() {
        Map.Entry entry;
        wx9 wx9Var;
        Iterator it = ((mw9) this.f).iterator();
        do {
            iw9 iw9Var = (iw9) it;
            if (iw9Var.hasNext()) {
                entry = (Map.Entry) iw9Var.next();
                entry.getClass();
                wx9Var = (wx9) entry.getValue();
            } else {
                return null;
            }
        } while (!lv5.a((String) entry.getKey(), "androidx.lifecycle.internal.SavedStateHandlesProvider"));
        return wx9Var;
    }

    public final void e(android.util.AttributeSet r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cq.e(android.util.AttributeSet, int):void");
    }

    public final void f(String str, wx9 wx9Var) {
        Object obj;
        wx9Var.getClass();
        mw9 mw9Var = (mw9) this.f;
        jw9 c = mw9Var.c(str);
        if (c != null) {
            obj = c.b;
        } else {
            jw9 jw9Var = new jw9(str, wx9Var);
            mw9Var.d++;
            jw9 jw9Var2 = mw9Var.b;
            if (jw9Var2 == null) {
                mw9Var.a = jw9Var;
                mw9Var.b = jw9Var;
            } else {
                jw9Var2.c = jw9Var;
                jw9Var.d = jw9Var2;
                mw9Var.b = jw9Var;
            }
            obj = null;
        }
        if (((wx9) obj) == null) {
            return;
        }
        qf6.j("SavedStateProvider with the given key is already registered");
    }

    public final void g() {
        if (this.e) {
            na9 na9Var = (na9) this.b;
            if (na9Var == null) {
                na9Var = new na9(this);
            }
            this.b = na9Var;
            try {
                c66.class.getDeclaredConstructor(null);
                na9 na9Var2 = (na9) this.b;
                if (na9Var2 != null) {
                    na9Var2.a.add(c66.class.getName());
                    return;
                }
                return;
            } catch (NoSuchMethodException e) {
                String simpleName = c66.class.getSimpleName();
                throw new IllegalArgumentException("Class " + simpleName + " must have default constructor in order to be automatically recreated", e);
            }
        }
        une.b("Can not perform this action after onSaveInstanceState");
    }

    public cq() {
        this.f = new mw9();
        this.e = true;
    }
}
