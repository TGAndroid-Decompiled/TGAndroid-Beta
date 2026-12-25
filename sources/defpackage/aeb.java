package defpackage;

import java.util.ArrayList;
public final class aeb implements Runnable {
    public final byte a;
    public final beb b;

    public aeb(beb bebVar, byte b) {
        this.a = b;
        this.b = bebVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        beb bebVar = this.b;
        switch (b) {
            case 0:
                bebVar.r = false;
                bebVar.invalidate();
                bebVar.a();
                bebVar.c();
                return;
            case 1:
                bebVar.invalidate();
                return;
            default:
                bebVar.setMessageCell(null);
                ArrayList arrayList = bebVar.N;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((vi9) obj).y(true);
                }
                arrayList.clear();
                return;
        }
    }
}
