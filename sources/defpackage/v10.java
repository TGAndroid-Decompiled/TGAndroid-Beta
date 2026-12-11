package defpackage;

import android.view.TextureView;
import android.view.ViewGroup;
import android.view.ViewParent;
public final class v10 {
    public Object a;
    public Object b;
    public Object c;
    public boolean d;
    public int e;
    public int f;
    public boolean g;

    public final void a(TextureView textureView) {
        TextureView textureView2 = (TextureView) this.a;
        if (textureView2 != textureView) {
            if (textureView2 != null) {
                ViewParent parent = textureView2.getParent();
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView((TextureView) this.a);
                }
                this.a = null;
            }
            this.d = false;
            this.a = textureView;
            fm3 fm3Var = (fm3) this.b;
            if (fm3Var != null) {
                fm3Var.a(textureView);
            }
        }
    }
}
