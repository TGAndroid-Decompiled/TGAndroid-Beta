package defpackage;

import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Map;
import java.util.WeakHashMap;
public final class vjd extends Fragment implements t96 {
    public static final WeakHashMap b = new WeakHashMap();
    public final gn8 a = new gn8();

    @Override
    public final void a(String str, p96 p96Var) {
        this.a.a(str, p96Var);
    }

    @Override
    public final p96 b(Class cls, String str) {
        return (p96) cls.cast(((Map) this.a.b).get(str));
    }

    @Override
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        for (p96 p96Var : ((Map) this.a.b).values()) {
            p96Var.dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override
    public final Activity e() {
        return getActivity();
    }

    @Override
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        for (p96 p96Var : ((Map) this.a.b).values()) {
            p96Var.onActivityResult(i, i2, intent);
        }
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.a.b(bundle);
    }

    @Override
    public final void onDestroy() {
        super.onDestroy();
        gn8 gn8Var = this.a;
        gn8Var.a = (byte) 5;
        for (p96 p96Var : ((Map) gn8Var.b).values()) {
            p96Var.onDestroy();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        gn8 gn8Var = this.a;
        gn8Var.a = (byte) 3;
        for (p96 p96Var : ((Map) gn8Var.b).values()) {
            p96Var.onResume();
        }
    }

    @Override
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.a.c(bundle);
    }

    @Override
    public final void onStart() {
        super.onStart();
        gn8 gn8Var = this.a;
        gn8Var.a = (byte) 2;
        for (p96 p96Var : ((Map) gn8Var.b).values()) {
            p96Var.onStart();
        }
    }

    @Override
    public final void onStop() {
        super.onStop();
        gn8 gn8Var = this.a;
        gn8Var.a = (byte) 4;
        for (p96 p96Var : ((Map) gn8Var.b).values()) {
            p96Var.onStop();
        }
    }
}
