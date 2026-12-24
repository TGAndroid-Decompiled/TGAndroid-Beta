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
        w5c.h("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
        return null;
    }

    public final xba d() {
        Map.Entry entry;
        xba xbaVar;
        Iterator it = ((oaa) this.f).iterator();
        do {
            kaa kaaVar = (kaa) it;
            if (kaaVar.hasNext()) {
                entry = (Map.Entry) kaaVar.next();
                entry.getClass();
                xbaVar = (xba) entry.getValue();
            } else {
                return null;
            }
        } while (!q46.a((String) entry.getKey(), "androidx.lifecycle.internal.SavedStateHandlesProvider"));
        return xbaVar;
    }

    public final void e(android.util.AttributeSet r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pq.e(android.util.AttributeSet, int):void");
    }

    public final void f(String str, xba xbaVar) {
        Object obj;
        xbaVar.getClass();
        oaa oaaVar = (oaa) this.f;
        laa c = oaaVar.c(str);
        if (c != null) {
            obj = c.b;
        } else {
            laa laaVar = new laa(str, xbaVar);
            oaaVar.d++;
            laa laaVar2 = oaaVar.b;
            if (laaVar2 == null) {
                oaaVar.a = laaVar;
                oaaVar.b = laaVar;
            } else {
                laaVar2.c = laaVar;
                laaVar.d = laaVar2;
                oaaVar.b = laaVar;
            }
            obj = null;
        }
        if (((xba) obj) == null) {
            return;
        }
        wo6.j("SavedStateProvider with the given key is already registered");
    }

    public final void g() {
        if (this.e) {
            qn9 qn9Var = (qn9) this.b;
            if (qn9Var == null) {
                qn9Var = new qn9(this);
            }
            this.b = qn9Var;
            try {
                tf6.class.getDeclaredConstructor(null);
                qn9 qn9Var2 = (qn9) this.b;
                if (qn9Var2 != null) {
                    qn9Var2.a.add(tf6.class.getName());
                    return;
                }
                return;
            } catch (NoSuchMethodException e) {
                String simpleName = tf6.class.getSimpleName();
                throw new IllegalArgumentException("Class " + simpleName + " must have default constructor in order to be automatically recreated", e);
            }
        }
        w5c.h("Can not perform this action after onSaveInstanceState");
    }

    public pq() {
        this.f = new oaa();
        this.e = true;
    }
}
