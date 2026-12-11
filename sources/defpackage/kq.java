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
    public final ay4 a;
    public final jq b;
    public boolean c;

    public kq(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        g1c.a(context);
        this.c = false;
        lzb.a(getContext(), this);
        ay4 ay4Var = new ay4(this);
        this.a = ay4Var;
        ay4Var.h(attributeSet, i);
        jq jqVar = new jq(this);
        this.b = jqVar;
        jqVar.t(attributeSet, i);
    }

    @Override
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        ay4 ay4Var = this.a;
        if (ay4Var != null) {
            ay4Var.b();
        }
        jq jqVar = this.b;
        if (jqVar != null) {
            jqVar.d();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        ay4 ay4Var = this.a;
        if (ay4Var != null) {
            return ay4Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        ay4 ay4Var = this.a;
        if (ay4Var != null) {
            return ay4Var.g();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        m54 m54Var;
        jq jqVar = this.b;
        if (jqVar == null || (m54Var = (m54) jqVar.d) == null) {
            return null;
        }
        return (ColorStateList) m54Var.c;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        m54 m54Var;
        jq jqVar = this.b;
        if (jqVar == null || (m54Var = (m54) jqVar.d) == null) {
            return null;
        }
        return (PorterDuff.Mode) m54Var.d;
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
        ay4 ay4Var = this.a;
        if (ay4Var != null) {
            ay4Var.i();
        }
    }

    @Override
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        ay4 ay4Var = this.a;
        if (ay4Var != null) {
            ay4Var.j(i);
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
                Drawable a = b0e.a(imageView.getContext(), i);
                if (a != null) {
                    lt3.a(a);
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
        ay4 ay4Var = this.a;
        if (ay4Var != null) {
            ay4Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        ay4 ay4Var = this.a;
        if (ay4Var != null) {
            ay4Var.q(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        jq jqVar = this.b;
        if (jqVar != null) {
            m54 m54Var = (m54) jqVar.d;
            m54 m54Var2 = m54Var;
            if (m54Var == null) {
                Object obj = new Object();
                jqVar.d = obj;
                m54Var2 = obj;
            }
            m54Var2.c = colorStateList;
            m54Var2.b = true;
            jqVar.d();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        jq jqVar = this.b;
        if (jqVar != null) {
            m54 m54Var = (m54) jqVar.d;
            m54 m54Var2 = m54Var;
            if (m54Var == null) {
                Object obj = new Object();
                jqVar.d = obj;
                m54Var2 = obj;
            }
            m54Var2.d = mode;
            m54Var2.a = true;
            jqVar.d();
        }
    }
}
