package defpackage;

import android.graphics.Rect;
import android.text.Layout;
import android.text.StaticLayout;
public final class mv9 implements p5c {
    public final byte a = 0;
    public final Object b;
    public final Object c;

    public mv9(StaticLayout staticLayout, Rect rect) {
        this.b = staticLayout;
        this.c = rect;
    }

    @Override
    public final Layout a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return (StaticLayout) obj;
            default:
                aod aodVar = (aod) obj;
                bod bodVar = aodVar.h;
                if (bodVar == null) {
                    bod bodVar2 = new bod(aodVar);
                    aodVar.h = bodVar2;
                    return bodVar2;
                }
                return bodVar;
        }
    }

    @Override
    public final Rect c() {
        switch (this.a) {
            case 0:
                return (Rect) this.c;
            default:
                return null;
        }
    }

    @Override
    public final CharSequence getPrefix() {
        byte b = this.a;
        return null;
    }

    @Override
    public final int getRow() {
        switch (this.a) {
            case 0:
                return 0;
            default:
                return ((y2a) this.c).a0;
        }
    }

    @Override
    public final CharSequence getText() {
        switch (this.a) {
            case 0:
                StaticLayout staticLayout = (StaticLayout) this.b;
                if (staticLayout == null) {
                    return null;
                }
                return staticLayout.getText();
            default:
                Layout a = a();
                if (a == null) {
                    return null;
                }
                return a.getText();
        }
    }

    @Override
    public final int getX() {
        switch (this.a) {
            case 0:
                return 0;
            default:
                y2a y2aVar = (y2a) this.c;
                return (y2aVar.Y - y2aVar.p0) + ((aod) this.b).b;
        }
    }

    @Override
    public final int getY() {
        switch (this.a) {
            case 0:
                return 0;
            default:
                return ((y2a) this.c).Z + ((aod) this.b).c;
        }
    }

    public mv9(y2a y2aVar, aod aodVar) {
        this.c = y2aVar;
        this.b = aodVar;
    }
}
