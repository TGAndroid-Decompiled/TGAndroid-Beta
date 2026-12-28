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
public final class aq {
    public Parcelable a;
    public Object b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final Object f;

    public aq(TextView textView) {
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
        zp zpVar = (zp) this.f;
        Drawable checkMarkDrawable = zpVar.getCheckMarkDrawable();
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
                    mutate.setState(zpVar.getDrawableState());
                }
                zpVar.setCheckMarkDrawable(mutate);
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
        vce.b("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
        return null;
    }

    public final z1a d() {
        Map.Entry entry;
        z1a z1aVar;
        Iterator it = ((r0a) this.f).iterator();
        do {
            n0a n0aVar = (n0a) it;
            if (n0aVar.hasNext()) {
                entry = (Map.Entry) n0aVar.next();
                entry.getClass();
                z1aVar = (z1a) entry.getValue();
            } else {
                return null;
            }
        } while (!uy5.a((String) entry.getKey(), "androidx.lifecycle.internal.SavedStateHandlesProvider"));
        return z1aVar;
    }

    public final void e(android.util.AttributeSet r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aq.e(android.util.AttributeSet, int):void");
    }

    public final void f(String str, z1a z1aVar) {
        Object obj;
        z1aVar.getClass();
        r0a r0aVar = (r0a) this.f;
        o0a c = r0aVar.c(str);
        if (c != null) {
            obj = c.b;
        } else {
            o0a o0aVar = new o0a(str, z1aVar);
            r0aVar.d++;
            o0a o0aVar2 = r0aVar.b;
            if (o0aVar2 == null) {
                r0aVar.a = o0aVar;
                r0aVar.b = o0aVar;
            } else {
                o0aVar2.c = o0aVar;
                o0aVar.d = o0aVar2;
                r0aVar.b = o0aVar;
            }
            obj = null;
        }
        if (((z1a) obj) == null) {
            return;
        }
        ji6.l("SavedStateProvider with the given key is already registered");
    }

    public final void g() {
        if (this.e) {
            ge9 ge9Var = (ge9) this.b;
            if (ge9Var == null) {
                ge9Var = new ge9(this);
            }
            this.b = ge9Var;
            try {
                j96.class.getDeclaredConstructor(null);
                ge9 ge9Var2 = (ge9) this.b;
                if (ge9Var2 != null) {
                    ge9Var2.a.add(j96.class.getName());
                    return;
                }
                return;
            } catch (NoSuchMethodException e) {
                String simpleName = j96.class.getSimpleName();
                throw new IllegalArgumentException("Class " + simpleName + " must have default constructor in order to be automatically recreated", e);
            }
        }
        vce.b("Can not perform this action after onSaveInstanceState");
    }

    public aq() {
        this.f = new r0a();
        this.e = true;
    }
}
