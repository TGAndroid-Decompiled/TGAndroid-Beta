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
public final class gp {
    public Parcelable a;
    public Object b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final Object f;

    public gp(TextView textView) {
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
        fp fpVar = (fp) this.f;
        Drawable checkMarkDrawable = fpVar.getCheckMarkDrawable();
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
                    mutate.setState(fpVar.getDrawableState());
                }
                fpVar.setCheckMarkDrawable(mutate);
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
        fpb.c("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
        return null;
    }

    public final w0a d() {
        Map.Entry entry;
        w0a w0aVar;
        Iterator it = ((qz9) this.f).iterator();
        do {
            mz9 mz9Var = (mz9) it;
            if (mz9Var.hasNext()) {
                entry = (Map.Entry) mz9Var.next();
                entry.getClass();
                w0aVar = (w0a) entry.getValue();
            } else {
                return null;
            }
        } while (!dw5.a((String) entry.getKey(), "androidx.lifecycle.internal.SavedStateHandlesProvider"));
        return w0aVar;
    }

    public final void e(android.util.AttributeSet r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gp.e(android.util.AttributeSet, int):void");
    }

    public final void f(String str, w0a w0aVar) {
        Object obj;
        w0aVar.getClass();
        qz9 qz9Var = (qz9) this.f;
        nz9 h = qz9Var.h(str);
        if (h != null) {
            obj = h.b;
        } else {
            nz9 nz9Var = new nz9(str, w0aVar);
            qz9Var.d++;
            nz9 nz9Var2 = qz9Var.b;
            if (nz9Var2 == null) {
                qz9Var.a = nz9Var;
                qz9Var.b = nz9Var;
            } else {
                nz9Var2.c = nz9Var;
                nz9Var.d = nz9Var2;
                qz9Var.b = nz9Var;
            }
            obj = null;
        }
        if (((w0a) obj) == null) {
            return;
        }
        eg6.i("SavedStateProvider with the given key is already registered");
    }

    public final void g() {
        if (this.e) {
            xc9 xc9Var = (xc9) this.b;
            if (xc9Var == null) {
                xc9Var = new xc9(this);
            }
            this.b = xc9Var;
            try {
                a76.class.getDeclaredConstructor(null);
                xc9 xc9Var2 = (xc9) this.b;
                if (xc9Var2 != null) {
                    xc9Var2.a.add(a76.class.getName());
                    return;
                }
                return;
            } catch (NoSuchMethodException e) {
                String simpleName = a76.class.getSimpleName();
                throw new IllegalArgumentException("Class " + simpleName + " must have default constructor in order to be automatically recreated", e);
            }
        }
        fpb.c("Can not perform this action after onSaveInstanceState");
    }

    public gp() {
        this.f = new qz9();
        this.e = true;
    }
}
