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
        trb.b("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
        return null;
    }

    public final s2a d() {
        Map.Entry entry;
        s2a s2aVar;
        Iterator it = ((m1a) this.f).iterator();
        do {
            i1a i1aVar = (i1a) it;
            if (i1aVar.hasNext()) {
                entry = (Map.Entry) i1aVar.next();
                entry.getClass();
                s2aVar = (s2a) entry.getValue();
            } else {
                return null;
            }
        } while (!ey5.a((String) entry.getKey(), "androidx.lifecycle.internal.SavedStateHandlesProvider"));
        return s2aVar;
    }

    public final void e(android.util.AttributeSet r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.op.e(android.util.AttributeSet, int):void");
    }

    public final void f(String str, s2a s2aVar) {
        Object obj;
        s2aVar.getClass();
        m1a m1aVar = (m1a) this.f;
        j1a h = m1aVar.h(str);
        if (h != null) {
            obj = h.b;
        } else {
            j1a j1aVar = new j1a(str, s2aVar);
            m1aVar.d++;
            j1a j1aVar2 = m1aVar.b;
            if (j1aVar2 == null) {
                m1aVar.a = j1aVar;
                m1aVar.b = j1aVar;
            } else {
                j1aVar2.c = j1aVar;
                j1aVar.d = j1aVar2;
                m1aVar.b = j1aVar;
            }
            obj = null;
        }
        if (((s2a) obj) == null) {
            return;
        }
        hi6.j("SavedStateProvider with the given key is already registered");
    }

    public final void g() {
        if (this.e) {
            ze9 ze9Var = (ze9) this.b;
            if (ze9Var == null) {
                ze9Var = new ze9(this);
            }
            this.b = ze9Var;
            try {
                e96.class.getDeclaredConstructor(null);
                ze9 ze9Var2 = (ze9) this.b;
                if (ze9Var2 != null) {
                    ze9Var2.a.add(e96.class.getName());
                    return;
                }
                return;
            } catch (NoSuchMethodException e) {
                String simpleName = e96.class.getSimpleName();
                throw new IllegalArgumentException("Class " + simpleName + " must have default constructor in order to be automatically recreated", e);
            }
        }
        trb.b("Can not perform this action after onSaveInstanceState");
    }

    public op() {
        this.f = new m1a();
        this.e = true;
    }
}
