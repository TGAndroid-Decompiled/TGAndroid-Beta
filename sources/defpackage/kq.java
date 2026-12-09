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
public class kq extends ImageView {
    public final cy4 a;
    public final jq b;
    public boolean c;

    public kq(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m1c.a(context);
        this.c = false;
        qzb.a(getContext(), this);
        cy4 cy4Var = new cy4(this);
        this.a = cy4Var;
        cy4Var.h(attributeSet, i);
        jq jqVar = new jq(this);
        this.b = jqVar;
        jqVar.u(attributeSet, i);
    }

    @Override
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        cy4 cy4Var = this.a;
        if (cy4Var != null) {
            cy4Var.b();
        }
        jq jqVar = this.b;
        if (jqVar != null) {
            jqVar.d();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        cy4 cy4Var = this.a;
        if (cy4Var != null) {
            return cy4Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        cy4 cy4Var = this.a;
        if (cy4Var != null) {
            return cy4Var.g();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        o54 o54Var;
        jq jqVar = this.b;
        if (jqVar == null || (o54Var = (o54) jqVar.d) == null) {
            return null;
        }
        return (ColorStateList) o54Var.c;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        o54 o54Var;
        jq jqVar = this.b;
        if (jqVar == null || (o54Var = (o54) jqVar.d) == null) {
            return null;
        }
        return (PorterDuff.Mode) o54Var.d;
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
        cy4 cy4Var = this.a;
        if (cy4Var != null) {
            cy4Var.i();
        }
    }

    @Override
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        cy4 cy4Var = this.a;
        if (cy4Var != null) {
            cy4Var.j(i);
        }
    }

    @Override
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        jq jqVar = this.b;
        if (jqVar != null) {
            jqVar.d();
        }
    }

    @Override
    public void setImageDrawable(Drawable drawable) {
        jq jqVar = this.b;
        if (jqVar != null && drawable != null && !this.c) {
            jqVar.b = drawable.getLevel();
        }
        super.setImageDrawable(drawable);
        if (jqVar != null) {
            jqVar.d();
            if (!this.c) {
                ImageView imageView = (ImageView) jqVar.c;
                if (imageView.getDrawable() != null) {
                    imageView.getDrawable().setLevel(jqVar.b);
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
        jq jqVar = this.b;
        if (jqVar != null) {
            ImageView imageView = (ImageView) jqVar.c;
            if (i != 0) {
                Drawable a = i0e.a(imageView.getContext(), i);
                if (a != null) {
                    nt3.a(a);
                }
                imageView.setImageDrawable(a);
            } else {
                imageView.setImageDrawable(null);
            }
            jqVar.d();
        }
    }

    @Override
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        jq jqVar = this.b;
        if (jqVar != null) {
            jqVar.d();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        cy4 cy4Var = this.a;
        if (cy4Var != null) {
            cy4Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        cy4 cy4Var = this.a;
        if (cy4Var != null) {
            cy4Var.q(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        jq jqVar = this.b;
        if (jqVar != null) {
            o54 o54Var = (o54) jqVar.d;
            o54 o54Var2 = o54Var;
            if (o54Var == null) {
                Object obj = new Object();
                jqVar.d = obj;
                o54Var2 = obj;
            }
            o54Var2.c = colorStateList;
            o54Var2.b = true;
            jqVar.d();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        jq jqVar = this.b;
        if (jqVar != null) {
            o54 o54Var = (o54) jqVar.d;
            o54 o54Var2 = o54Var;
            if (o54Var == null) {
                Object obj = new Object();
                jqVar.d = obj;
                o54Var2 = obj;
            }
            o54Var2.d = mode;
            o54Var2.a = true;
            jqVar.d();
        }
    }
}
