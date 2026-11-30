package defpackage;

import android.graphics.Path;
import android.text.Layout;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;
public class ura extends Path {
    public final View a;
    public final Layout b;
    public final Stack c;
    public final List d;
    public final int e;
    public final int f;
    public final ArrayList g;

    public ura(View view, Layout layout, Stack stack, List list, int i, int i2, ArrayList arrayList) {
        this.a = view;
        this.b = layout;
        this.c = stack;
        this.d = list;
        this.e = i;
        this.f = i2;
        this.g = arrayList;
    }

    @Override
    public final void addRect(float r7, float r8, float r9, float r10, android.graphics.Path.Direction r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ura.addRect(float, float, float, float, android.graphics.Path$Direction):void");
    }
}
