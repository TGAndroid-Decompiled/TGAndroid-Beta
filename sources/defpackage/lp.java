package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;
public class lp extends ImageView {
    public final sv4 a;
    public final kp b;
    public boolean c;

    public lp(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        vwb.a(context);
        this.c = false;
        zub.a(getContext(), this);
        sv4 sv4Var = new sv4(this);
        this.a = sv4Var;
        sv4Var.h(attributeSet, i);
        kp kpVar = new kp(this);
        this.b = kpVar;
        kpVar.t(attributeSet, i);
    }

    @Override
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        sv4 sv4Var = this.a;
        if (sv4Var != null) {
            sv4Var.b();
        }
        kp kpVar = this.b;
        if (kpVar != null) {
            kpVar.b();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        sv4 sv4Var = this.a;
        if (sv4Var != null) {
            return sv4Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        sv4 sv4Var = this.a;
        if (sv4Var != null) {
            return sv4Var.g();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        o34 o34Var;
        kp kpVar = this.b;
        if (kpVar == null || (o34Var = (o34) kpVar.d) == null) {
            return null;
        }
        return (ColorStateList) o34Var.c;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        o34 o34Var;
        kp kpVar = this.b;
        if (kpVar == null || (o34Var = (o34) kpVar.d) == null) {
            return null;
        }
        return (PorterDuff.Mode) o34Var.d;
    }

    @Override
    public final boolean hasOverlappingRendering() {
        if (!(((ImageView) this.b.c).getBackground() instanceof RippleDrawable) && super.hasOverlappingRendering()) {
            return true;
        }
        return false;
    }

    @Override
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        sv4 sv4Var = this.a;
        if (sv4Var != null) {
            sv4Var.i();
        }
    }

    @Override
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        sv4 sv4Var = this.a;
        if (sv4Var != null) {
            sv4Var.j(i);
        }
    }

    @Override
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        kp kpVar = this.b;
        if (kpVar != null) {
            kpVar.b();
        }
    }

    @Override
    public void setImageDrawable(Drawable drawable) {
        kp kpVar = this.b;
        if (kpVar != null && drawable != null && !this.c) {
            kpVar.b = drawable.getLevel();
        }
        super.setImageDrawable(drawable);
        if (kpVar != null) {
            kpVar.b();
            if (!this.c) {
                ImageView imageView = (ImageView) kpVar.c;
                if (imageView.getDrawable() != null) {
                    imageView.getDrawable().setLevel(kpVar.b);
                }
            }
        }
    }

    @Override
    public void setImageLevel(int i) {
        super.setImageLevel(i);
        this.c = true;
    }

    @Override
    public void setImageResource(int i) {
        kp kpVar = this.b;
        if (kpVar != null) {
            ImageView imageView = (ImageView) kpVar.c;
            if (i != 0) {
                Drawable a = svd.a(imageView.getContext(), i);
                if (a != null) {
                    pr3.a(a);
                }
                imageView.setImageDrawable(a);
            } else {
                imageView.setImageDrawable(null);
            }
            kpVar.b();
        }
    }

    @Override
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        kp kpVar = this.b;
        if (kpVar != null) {
            kpVar.b();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        sv4 sv4Var = this.a;
        if (sv4Var != null) {
            sv4Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        sv4 sv4Var = this.a;
        if (sv4Var != null) {
            sv4Var.q(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        kp kpVar = this.b;
        if (kpVar != null) {
            o34 o34Var = (o34) kpVar.d;
            o34 o34Var2 = o34Var;
            if (o34Var == null) {
                Object obj = new Object();
                kpVar.d = obj;
                o34Var2 = obj;
            }
            o34Var2.c = colorStateList;
            o34Var2.b = true;
            kpVar.b();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        kp kpVar = this.b;
        if (kpVar != null) {
            o34 o34Var = (o34) kpVar.d;
            o34 o34Var2 = o34Var;
            if (o34Var == null) {
                Object obj = new Object();
                kpVar.d = obj;
                o34Var2 = obj;
            }
            o34Var2.d = mode;
            o34Var2.a = true;
            kpVar.b();
        }
    }
}
