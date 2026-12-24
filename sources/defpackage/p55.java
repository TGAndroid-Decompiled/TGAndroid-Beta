package defpackage;

import android.graphics.Canvas;
import android.graphics.RenderNode;
public final class p55 {
    public final RenderNode a = ay1.o();

    public final Canvas a(int i, int i2) {
        this.a.setPosition(0, 0, i, i2);
        return this.a.beginRecording(i, i2);
    }

    public final void b() {
        this.a.endRecording();
    }
}
