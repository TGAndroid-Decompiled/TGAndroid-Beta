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
public final class pq {
    public Parcelable a;
    public Object b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final Object f;

    public pq(TextView textView) {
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
        oq oqVar = (oq) this.f;
        Drawable checkMarkDrawable = oqVar.getCheckMarkDrawable();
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
                    mutate.setState(oqVar.getDrawableState());
                }
                oqVar.setCheckMarkDrawable(mutate);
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
        qac.g("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
        return null;
    }

    public final xaa d() {
        Map.Entry entry;
        xaa xaaVar;
        Iterator it = ((o9a) this.f).iterator();
        do {
            k9a k9aVar = (k9a) it;
            if (k9aVar.hasNext()) {
                entry = (Map.Entry) k9aVar.next();
                entry.getClass();
                xaaVar = (xaa) entry.getValue();
            } else {
                return null;
            }
        } while (!n46.a((String) entry.getKey(), "androidx.lifecycle.internal.SavedStateHandlesProvider"));
        return xaaVar;
    }

    public final void e(android.util.AttributeSet r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pq.e(android.util.AttributeSet, int):void");
    }

    public final void f(String str, xaa xaaVar) {
        Object obj;
        xaaVar.getClass();
        o9a o9aVar = (o9a) this.f;
        l9a c = o9aVar.c(str);
        if (c != null) {
            obj = c.b;
        } else {
            l9a l9aVar = new l9a(str, xaaVar);
            o9aVar.d++;
            l9a l9aVar2 = o9aVar.b;
            if (l9aVar2 == null) {
                o9aVar.a = l9aVar;
                o9aVar.b = l9aVar;
            } else {
                l9aVar2.c = l9aVar;
                l9aVar.d = l9aVar2;
                o9aVar.b = l9aVar;
            }
            obj = null;
        }
        if (((xaa) obj) == null) {
            return;
        }
        to6.k("SavedStateProvider with the given key is already registered");
    }

    public final void g() {
        if (this.e) {
            qm9 qm9Var = (qm9) this.b;
            if (qm9Var == null) {
                qm9Var = new qm9(this);
            }
            this.b = qm9Var;
            try {
                qf6.class.getDeclaredConstructor(null);
                qm9 qm9Var2 = (qm9) this.b;
                if (qm9Var2 != null) {
                    qm9Var2.a.add(qf6.class.getName());
                    return;
                }
                return;
            } catch (NoSuchMethodException e) {
                String simpleName = qf6.class.getSimpleName();
                throw new IllegalArgumentException("Class " + simpleName + " must have default constructor in order to be automatically recreated", e);
            }
        }
        qac.g("Can not perform this action after onSaveInstanceState");
    }

    public pq() {
        this.f = new o9a();
        this.e = true;
    }
}
